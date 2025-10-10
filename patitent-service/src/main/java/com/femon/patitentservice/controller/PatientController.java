package com.femon.patitentservice.controller;


import com.femon.patitentservice.dto.PatientRequestDTO;
import com.femon.patitentservice.dto.PatientResponseDTO;
import com.femon.patitentservice.dto.validators.CreatePatientValidationGroup;
import com.femon.patitentservice.mapper.PatientMapper;
import com.femon.patitentservice.service.PatientService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.groups.Default;
import lombok.Builder;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.BadRequestException;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/patients")
@RequiredArgsConstructor
@Tag(name = "Patients",description = "Api for managing patients")
public class PatientController {

    private final PatientService patientService;



    @GetMapping
    @Operation(summary = "Get all patients")
    public ResponseEntity<List<PatientResponseDTO>> getPatients() {
        List<PatientResponseDTO> patients = patientService.findAll();
        return ResponseEntity.ok().body(patients);
    }

    @PostMapping
    @Operation(summary = "Create New Patient")
    public ResponseEntity<PatientResponseDTO> createPatient(@Valid @RequestBody
                @Validated({Default.class, CreatePatientValidationGroup.class})PatientRequestDTO patientRequestDTO) {
        return ResponseEntity.ok().body(patientService.save(patientRequestDTO));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update Patient")
    public ResponseEntity<PatientResponseDTO> update(@PathVariable UUID id,@RequestBody @Validated({Default.class}) PatientRequestDTO patientRequestDTO) throws BadRequestException {
        PatientResponseDTO patientResponseDTO = patientService.update(patientRequestDTO,id);
        return ResponseEntity.ok().body(patientResponseDTO);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete Patient")
    public ResponseEntity<Void> deletePatient(@PathVariable UUID id) {
        patientService.deletePatient(id);
        return ResponseEntity.noContent().build();
    }

}
