package SkyMoonLoginSecurity.controllers;

import SkyMoonLoginSecurity.commons.DataResponse;
import SkyMoonLoginSecurity.commons.SaveDataResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class DataController {

    @GetMapping("/data-test")
    @PreAuthorize("hasAuthority('SCOPE_USER')")
    public ResponseEntity<DataResponse> dataTest(Authentication authentication) {

        DataResponse response = new DataResponse(
                "Data Test",
                authentication.getName(),
                authentication.getAuthorities()
                        .stream()
                        .map(GrantedAuthority::getAuthority)
                        .toList()
        );

        return ResponseEntity.ok(response);
    }

    @PostMapping("/save-data")
    @PreAuthorize("hasAuthority('SCOPE_ADMIN')")
    public ResponseEntity<SaveDataResponse> saveData(
            @RequestParam String data) {

        SaveDataResponse response = new SaveDataResponse(data);

        return ResponseEntity.ok(response);
    }
}