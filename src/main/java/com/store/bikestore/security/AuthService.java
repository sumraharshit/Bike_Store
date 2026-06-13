package com.store.bikestore.security;

import java.util.Optional;
import java.util.Set;

import org.apache.coyote.BadRequestException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;

import com.store.bikestore.exceptions.UsernameAlreadyExistsException;
import com.store.bikestore.model.entities.Customers;
import com.store.bikestore.repository.CustomersRepository;
import com.store.bikestore.utility.AuthProviderType;
import com.store.bikestore.utility.RoleType;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuthService {

	private final AuthenticationManager authenticationManager;
	
	private final AuthUtil authUtil;
	
	private final UserRepository userRepository;
	
	private final BCryptPasswordEncoder bcryptPasswordEncoder;
	
	private final CustomersRepository customerRepository;
	
	public LoginResponseDto login(LoginRequestDto loginRequestDto) {
		Authentication authentication = authenticationManager.authenticate(
				new UsernamePasswordAuthenticationToken(loginRequestDto.getUsername(), loginRequestDto.getPassword())
				);
		
		User user = (User) authentication.getPrincipal();
		
		String token = authUtil.generateAccessToken(user);
		
		return new LoginResponseDto(token,user.getId());
	}

	public User initialSignup(SignupRequestDto signupRequestDto, AuthProviderType authProviderType, String providerId) {
		
		Optional<User> user = userRepository.findByUsername(signupRequestDto.getUsername());
		
		if(user.isPresent()) {
		 throw new UsernameAlreadyExistsException(signupRequestDto.getUsername() + " Already Exists");
		}
		
		User newUser = User.builder()
				 .username(signupRequestDto.getUsername())
				 .providerType(authProviderType)
				 .providerId(providerId)
				 .role(signupRequestDto.getRole())
				 .build();
		
		  if(authProviderType == AuthProviderType.EMAIL) {
			  newUser.setPassword(bcryptPasswordEncoder.encode(signupRequestDto.getPassword()));
		  }
		 
		newUser = userRepository.save(newUser);
		
		log.info(newUser.toString());
		
		Customers customer = Customers.builder()
							 .firstName(signupRequestDto.getFirstName())
							 .lastName(signupRequestDto.getLastName())
							 .email(newUser.getUsername())
							 .user(newUser)
							 .build();
		
		customerRepository.save(customer);
		
		return newUser;
		
	}
	
	//Controller Signup
	public SignupResponseDto signup(SignupRequestDto signupRequestDto) {
			
	
//	 System.out.println(newUser.getId() + " " + newUser.getUsername());
		User user = initialSignup(signupRequestDto, AuthProviderType.EMAIL, null);
	 return new SignupResponseDto(user.getId(), user.getUsername());
	
	
	
	}

	@Transactional
	public ResponseEntity<LoginResponseDto> handleOAuth2LoginRequest(OAuth2User oAuth2User, String registrationId) throws BadRequestException {
		//fetch providerID and the provider type from the OAuth2Token;
		//save the providerType and the providerId with the user
		// if user has an account: directly login;
		//else, signup the user
		
		//Step1 //fetch providerID and the providertype from the OAuth2Token;
		
		AuthProviderType providerType = authUtil.getProviderTypeFromRegistartionId(registrationId);
		
		String providerId = authUtil.getProviderIdUsingProviderTyep(oAuth2User, registrationId);
		
		//Step 2 //save the providerType and the providerId with the user
		
		User user = userRepository.findByProviderTypeAndProviderId(providerType, providerId).orElse(null);
		
		//so we also have a concept where the oauth providers can give us the email.
		//if we want to use the emails, as the username we can also do this.
		
		String email = oAuth2User.getAttribute("email");
		
		User userByEmail = userRepository.findByUsername(email).orElse(null);
		
		//if both usernameByEmail and user are null, then that means the user is new
		
		if(user == null && userByEmail == null) {
			
			String username = authUtil.getUsernameFromOAuth2Provider(oAuth2User, registrationId, providerId);
			String name = oAuth2User.getAttribute("name");
			log.info(name);
			
			user = initialSignup(new SignupRequestDto(username, null, name, name, Set.of(RoleType.CUSTOMER)), providerType, providerId);
		} else if(user!=null && userByEmail == null) {
			if(email!=null && !email.isBlank() && !email.equals(user.getUsername())) {
				user.setUsername(email);
				userRepository.save(user);
			}
		}else {
			throw new BadRequestException("The user already exist with the email:" + email);
		}
		
		//step 3 login
		
		LoginResponseDto loginResponseDto = new LoginResponseDto(authUtil.generateAccessToken(user), user.getId());
		
		return new ResponseEntity<LoginResponseDto>(loginResponseDto, HttpStatus.OK);
		
	}
	
}
