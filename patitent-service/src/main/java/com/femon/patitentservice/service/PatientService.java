package com.femon.patitentservice.service;

import com.femon.patitentservice.dto.PatientRequestDTO;
import com.femon.patitentservice.dto.PatientResponseDTO;
import com.femon.patitentservice.exception.EmailAlreadyExistException;
import com.femon.patitentservice.exception.PatientNotFountException;
import com.femon.patitentservice.mapper.PatientMapper;
import com.femon.patitentservice.model.Patient;
import com.femon.patitentservice.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.BadRequestException;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.DeleteMapping;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PatientService {

    private final PatientRepository repository;
    public List<PatientResponseDTO> findAll() {
        List<PatientResponseDTO> patientResponseDTOS = repository.findAll().stream()
                .map(PatientMapper::toDTO).toList();
        return patientResponseDTOS;
    }

    public PatientResponseDTO save(PatientRequestDTO patientRequestDTO) throws EmailAlreadyExistException {

        if(repository.existsByEmail(patientRequestDTO.getEmail())) {
            throw new EmailAlreadyExistException("Email already exists");
        }
        Patient patient = repository.save(PatientMapper.toPatient(patientRequestDTO));

            return PatientMapper.toDTO(patient);
    }

public  PatientResponseDTO update(PatientRequestDTO patientRequestDTO, UUID id) throws BadRequestException {
    Patient patient = repository.findById(id)
            .orElseThrow(() -> new PatientNotFountException("Patient not found  "+ id));

    if (!patient.getEmail().equals(patientRequestDTO.getEmail())
            && repository.existsByEmail(patientRequestDTO.getEmail())) {
        throw new EmailAlreadyExistException("Email already exists");
    }

    patient.setName(patientRequestDTO.getName());
    patient.setAddress(patientRequestDTO.getAddress());
    patient.setEmail(patientRequestDTO.getEmail());
    patient.setDateOfBirth(LocalDate.parse(patientRequestDTO.getDateOfBirth()));

    Patient updatedPatient = repository.save(patient);
    return PatientMapper.toDTO(updatedPatient);
}


    public void deletePatient(UUID id) {
        if (!repository.existsById(id)) {
            throw new PatientNotFountException("Patient not found with id: " + id);
        }
        repository.deleteById(id);
    }


}
