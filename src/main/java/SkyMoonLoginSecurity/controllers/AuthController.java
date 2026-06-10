package SkyMoonLoginSecurity.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.oauth2.jwt.*;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequiredArgsConstructor
public class AuthController {

    private static final String GRANT_TYPE_PASSWORD = "password";
    private static final String GRANT_TYPE_REFRESH = "refreshToken";

    private final JwtEncoder jwtEncoder;
    private final JwtDecoder jwtDecoder;
    private final AuthenticationManager authenticationManager;
    private final UserDetailsService userDetailsService;

    @PostMapping("/token")
    public ResponseEntity<Map<String, String>> generateToken(
            @RequestParam String grantType,
            @RequestParam(required = false) String username,
            @RequestParam(required = false) String password,
            @RequestParam(required = false) String userMail,
            @RequestParam(defaultValue = "false") boolean withRefreshToken,
            @RequestParam(required = false) String refreshToken) {

        String subject;
        String scope;

        System.out.println("Consola Valores: " + userMail);

        switch (grantType) {

            case GRANT_TYPE_PASSWORD -> {
                Authentication authentication = authenticationManager.authenticate(
                        new UsernamePasswordAuthenticationToken(username, password)
                );

                subject = authentication.getName();

                scope = authentication.getAuthorities()
                        .stream()
                        .map(GrantedAuthority::getAuthority)
                        .collect(Collectors.joining(" "));
            }

            case GRANT_TYPE_REFRESH -> {

                if (refreshToken == null || refreshToken.isBlank()) {
                    return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                            .body(Map.of("errorMessage", "El refreshToken es requerido"));
                }

                Jwt decodedJwt;

                try {
                    decodedJwt = jwtDecoder.decode(refreshToken);
                } catch (JwtException exception) {

                    return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                            .body(Map.of("errorMessage", exception.getMessage()));
                }

                subject = decodedJwt.getSubject();

                UserDetails userDetails = userDetailsService.loadUserByUsername(subject);

                scope = userDetails.getAuthorities()
                        .stream()
                        .map(GrantedAuthority::getAuthority)
                        .collect(Collectors.joining(" "));
            }

            default -> {
                return ResponseEntity.badRequest()
                        .body(Map.of("errorMessage", "grantType inválido"));
            }
        }

        Map<String, String> response = new HashMap<>();

        response.put("accessToken", generateAccessToken(subject, scope));

        if (withRefreshToken) {
            response.put("refreshToken", generateRefreshToken(subject, scope));
        }

        return ResponseEntity.ok(response);
    }

    private String generateAccessToken(String subject, String scope) {

        Instant instant = Instant.now();

        JwtClaimsSet claims = JwtClaimsSet.builder()
                .subject(subject)
                .issuer("security-service")
                .issuedAt(instant)
                .expiresAt(instant.plus(10, ChronoUnit.MINUTES))
                .claim("scope", scope)
                .build();

        return jwtEncoder.encode(JwtEncoderParameters.from(claims))
                .getTokenValue();
    }

    private String generateRefreshToken(String subject, String scope) {

        Instant instant = Instant.now();

        JwtClaimsSet claims = JwtClaimsSet.builder()
                .subject(subject)
                .issuer("security-service")
                .issuedAt(instant)
                .expiresAt(instant.plus(30, ChronoUnit.MINUTES))
                .claim("scope", scope)
                .build();

        return jwtEncoder.encode(JwtEncoderParameters.from(claims))
                .getTokenValue();
    }
}