package SkyMoonLoginSecurity.services;

import SkyMoonLoginSecurity.commons.entities.UserEntity;
import SkyMoonLoginSecurity.repositories.InUserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private final InUserRepository inUserRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        UserEntity user = this.inUserRepository.findByUsername(username).orElseThrow(() ->
                new UsernameNotFoundException("Usuario no encontrado"));

        return User.builder()
                .username(user.getUsername())
                .password(user.getUserPassword())
                .authorities(user.getRole().getRoleName())
                .build();
    }
}
