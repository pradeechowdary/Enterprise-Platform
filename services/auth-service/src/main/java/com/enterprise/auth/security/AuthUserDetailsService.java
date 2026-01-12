package com.enterprise.auth.security;

import com.enterprise.auth.model.AuthUser;
import com.enterprise.auth.repository.AuthUserRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

/**
 * Implementation of Spring Security's {@link UserDetailsService}.  Delegates to
 * {@link AuthUserRepository} for loading user data and converts it into
 * {@link UserDetails}.  This service is used by the security configuration
 * during authentication.
 */
@Service
public class AuthUserDetailsService implements UserDetailsService {
    private final AuthUserRepository repository;

    public AuthUserDetailsService(AuthUserRepository repository) {
        this.repository = repository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        AuthUser user = repository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + username));
        return new CustomUserDetails(user.getUsername(), user.getPassword(), user.getRoles());
    }
}
