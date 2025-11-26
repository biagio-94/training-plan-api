package it.hyperfit.trainingplan.api.controller;

import it.hyperfit.trainingplan.api.dto.UserSettingsDto;
import it.hyperfit.trainingplan.service.UserSettingsService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/me/settings")
@RequiredArgsConstructor
public class UserSettingsController {

    // private final UserSettingsService userSettingsService;

    // @GetMapping
    // public ResponseEntity<UserSettingsDto> getUserSettings(@AuthenticationPrincipal UserDetails userDetails) {
    //     UUID currentUserId = UUID.fromString(userDetails.getUsername());
    //     UserSettingsDto settings = userSettingsService.getUserSettings(currentUserId);
    //     return ResponseEntity.ok(settings);
    // }

    // @PutMapping
    // public ResponseEntity<UserSettingsDto> updateUserSettings(
    //         @AuthenticationPrincipal UserDetails userDetails,
    //         @Valid @RequestBody UserSettingsDto request) {
    //     UUID currentUserId = UUID.fromString(userDetails.getUsername());
    //     UserSettingsDto updatedSettings = userSettingsService.updateUserSettings(currentUserId, request);
    //     return ResponseEntity.ok(updatedSettings);
    // }
}