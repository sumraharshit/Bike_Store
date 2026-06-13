package com.store.bikestore.security;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.store.bikestore.utility.AuthProviderType;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

//	@Query(value="Select * From User u Where u.username := username", nativeQuery = true)
//	public UserDetails findByUsername(String username);
	
	Optional<User> findByUsername(String username);

	Optional<User> findByProviderTypeAndProviderId(AuthProviderType providerType, String providerId);

}
