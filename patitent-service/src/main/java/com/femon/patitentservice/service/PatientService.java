package com.femon.patitentservice.service;

import com.femon.patitentservice.dto.PatientRequestDTO;
import com.femon.patitentservice.dto.PatientResponseDTO;
import com.femon.patitentservice.exception.EmailAlreadyExistException;
import com.femon.patitentservice.mapper.PatientMapper;
import com.femon.patitentservice.model.Patient;
import com.femon.patitentservice.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.BadRequestException;
import org.springframework.stereotype.Service;

import java.util.List;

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


}
