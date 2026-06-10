package SkyMoonLoginSecurity.services;

import SkyMoonLoginSecurity.commons.DTO.UserDTO;
import SkyMoonLoginSecurity.commons.entities.RoleEntity;
import SkyMoonLoginSecurity.commons.entities.UserEntity;
import SkyMoonLoginSecurity.repositories.InRoleRepository;
import SkyMoonLoginSecurity.repositories.InUserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CreateUserService {

    private final InUserRepository inUserRepository;
    private final InRoleRepository inRoleRepository;
    private final PasswordEncoder passwordEncoder;

    public void createUser(UserDTO userDTO) {

        RoleEntity role = inRoleRepository.findByRoleName(userDTO.roleName())
                .orElseThrow(() -> new RuntimeException("Rol no encontrado"));

        UserEntity user = new UserEntity();

        user.setUsername(userDTO.username());
        user.setUserMail(userDTO.userMail());
        user.setUserPassword(
                passwordEncoder.encode(
                        userDTO.userPassword()
                )
        );
        user.setRole(role);

        this.inUserRepository.save(user);
    }
}
