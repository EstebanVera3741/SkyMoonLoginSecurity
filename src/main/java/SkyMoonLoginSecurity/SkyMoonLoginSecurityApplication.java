package SkyMoonLoginSecurity;

import SkyMoonLoginSecurity.configurations.PrivateKeyConfiguration;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@SpringBootApplication
@EnableConfigurationProperties(PrivateKeyConfiguration.class)
public class SkyMoonLoginSecurityApplication {

    public static void main(String[] args) {
        SpringApplication.run(SkyMoonLoginSecurityApplication.class, args);
    }
}
