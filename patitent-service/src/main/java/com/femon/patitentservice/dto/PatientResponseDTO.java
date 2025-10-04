package com.femon.patitentservice.dto;

import lombok.*;
import org.springframework.scheduling.annotation.Async;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PatientResponseDTO {

    private String id;
    private String name;
    private String email;
    private String address;
    private String dateOfBirth;
}
