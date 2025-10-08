package it.hyperfit.trainingplan.api.controller;

import it.hyperfit.trainingplan.service.JwtService;
import org.springframework.context.annotation.Profile;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;
import java.util.UUID;

@RestController
@Profile("dev")
public class DevAuthController {

    private final JwtService jwtService;

    public DevAuthController(JwtService jwtService) {
        this.jwtService = jwtService;
    }

    // GET /dev/token?userId=<uuid>  -> se non passato genera un uuid casuale
    @GetMapping("/dev/token")
    public Map<String, String> token(@RequestParam(required = false) String userId) {
        UUID uid = (userId == null || userId.isBlank()) ? UUID.randomUUID() : UUID.fromString(userId);
        String token = jwtService.generateToken(uid);
        return Map.of("token", token, "userId", uid.toString());
    }
}
