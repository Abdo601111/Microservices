package com.femon.patitentservice.exception;

import java.util.UUID;

public class PatientNotFountException extends RuntimeException {
    public PatientNotFountException(String patientNotFound) {
        super(patientNotFound );
    }
}
