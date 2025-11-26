package it.hyperfit.trainingplan.api.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Profile;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@Profile("dev")
@RequiredArgsConstructor
public class DevAuthController {

    // private final JwtEncoder jwtEncoder;

    // @GetMapping("/dev/token")
    // public Map<String, String> generateToken(@RequestParam(required = false) String userId) {
    //     UUID uid = (userId == null || userId.isBlank()) ? UUID.randomUUID() : UUID.fromString(userId);

    //     Instant now = Instant.now();
    //     JwtClaimsSet claims = JwtClaimsSet.builder()
    //             .issuer("self")
    //             .issuedAt(now)
    //             .expiresAt(now.plus(1, ChronoUnit.HOURS))
    //             .subject(uid.toString())
    //             .claim("roles", List.of("TRAINER")) // Default role for dev token
    //             .build();

    //     String token = this.jwtEncoder.encode(JwtEncoderParameters.from(claims)).getTokenValue();

    //     return Map.of("token", token, "userId", uid.toString());
    // }
}