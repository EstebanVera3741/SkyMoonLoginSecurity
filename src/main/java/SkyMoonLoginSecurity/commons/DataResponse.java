package SkyMoonLoginSecurity.commons;

import java.util.List;

public record DataResponse(
        String message,
        String username,
        List<String> authorities) {
}
