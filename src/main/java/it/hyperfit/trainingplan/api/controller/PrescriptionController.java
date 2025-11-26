package it.hyperfit.trainingplan.api.controller;

import it.hyperfit.trainingplan.api.dto.CreatePrescriptionRequest;
import it.hyperfit.trainingplan.api.dto.PrescriptionDto;
import it.hyperfit.trainingplan.service.ProgressionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/prescriptions")
@RequiredArgsConstructor
public class PrescriptionController {

    // private final ProgressionService progressionService;

    // @PostMapping
    // public ResponseEntity<PrescriptionDto> createPrescription(@Valid @RequestBody CreatePrescriptionRequest request) {
    //     PrescriptionDto createdPrescription = progressionService.createPrescription(request);
    //     return new ResponseEntity<>(createdPrescription, HttpStatus.CREATED);
    // }

    // @DeleteMapping("/{prescriptionId}")
    // @ResponseStatus(HttpStatus.NO_CONTENT)
    // public void deletePrescription(@PathVariable UUID prescriptionId) {
    //     progressionService.deletePrescription(prescriptionId);
    // }
}