package com.store.bikestore.security;

import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.store.bikestore.utility.AuthProviderType;
import com.store.bikestore.utility.RolePermissionMapping;
import com.store.bikestore.utility.RoleType;

import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@Builder
@Table(name = "storeUsers", indexes = {
		@Index(name = "idx_provider_id_provider_type", columnList = "providerId, providerType")
})
@AllArgsConstructor
@NoArgsConstructor
public class User implements UserDetails{
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	
	@JoinColumn(unique = true)
	private String username;
	
	private String password;
	
	@Enumerated(EnumType.STRING)
	private AuthProviderType providerType;
	
	private String providerId;
	
	@ElementCollection(fetch = FetchType.EAGER)
	@Enumerated(EnumType.STRING)
	//@Builder.Default
	private Set<RoleType> role = new HashSet<>();

	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
//		return role.stream()
//				    .map(r -> new SimpleGrantedAuthority("ROLE_" + r.name()))
//				    .collect(Collectors.toSet());
		
		Set<SimpleGrantedAuthority> authorities = new HashSet<>();
        role.forEach(
                role -> {
                    Set<SimpleGrantedAuthority> permissions = RolePermissionMapping.getAuthoritiesForRole(role);
                    authorities.addAll(permissions);
                    authorities.add(new SimpleGrantedAuthority("ROLE_"+role.name()));
                }
        );
        return authorities;
	}



}
