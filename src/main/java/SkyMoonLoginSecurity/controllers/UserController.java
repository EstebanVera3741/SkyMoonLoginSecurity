package SkyMoonLoginSecurity.controllers;

import SkyMoonLoginSecurity.commons.DTO.UserDTO;
import SkyMoonLoginSecurity.services.CreateUserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/users")
public class UserController {

    private final CreateUserService createUserService;

    @PostMapping
    @PreAuthorize("hasAuthority('SCOPE_ADMIN')")
    public ResponseEntity<Map<String, String>> createUser(@RequestBody UserDTO userDTO) {

        this.createUserService.createUser(userDTO);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(
                        Map.of(
                                "message",
                                "Usuario creado correctamente"
                        )
                );
    }
}
