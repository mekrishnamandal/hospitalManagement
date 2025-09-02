package com.codingshuttle.hospitalManagement.service;

import com.codingshuttle.hospitalManagement.entity.Appointment;
import com.codingshuttle.hospitalManagement.entity.Doctor;
import com.codingshuttle.hospitalManagement.entity.Patient;
import com.codingshuttle.hospitalManagement.repository.AppointmentRepository;
import com.codingshuttle.hospitalManagement.repository.DoctorRepository;
import com.codingshuttle.hospitalManagement.repository.PatientRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final DoctorRepository doctorRepository;
    private final PatientRepository patientRepository;
//    private final ModelMapper modelMapper;

    @Transactional
//    @Secured("ROLE_PATIENT")
    public Appointment createNewAppointment(Appointment appointment, Long doctorId, Long patientId) {
        Doctor doctor = doctorRepository.findById(doctorId).orElseThrow();
        Patient patient = patientRepository.findById(patientId).orElseThrow();

        if (appointment.getId() != null) throw new IllegalArgumentException("Appointment should not have ID");

        appointment.setPatient(patient);
        appointment.setDoctor(doctor);

        patient.getAppointments().add(appointment); // to maintain consistency

        return appointmentRepository.save(appointment);
    }

    @Transactional
//    @PreAuthorize("hasAuthority('appointment:write') or #doctorId == authentication.principal.id")
    public Appointment reAssignAppointmentToAnotherDoctor(Long appointmentId, Long doctorId) {
        Appointment appointment = appointmentRepository.findById(appointmentId).orElseThrow();
        Doctor doctor = doctorRepository.findById(doctorId).orElseThrow();

        appointment.setDoctor(doctor); // this will automatically call the update, because it is dirty

        doctor.getAppointments().add(appointment); // just for bidirectional consistency

        return appointment;
    }

//        Patient patient = patientRepository.findById(patientId)
//                .orElseThrow(() -> new EntityNotFoundException("Patient not found with ID: " + patientId));
//        Doctor doctor = doctorRepository.findById(doctorId)
//                .orElseThrow(() -> new EntityNotFoundException("Doctor not found with ID: " + doctorId));
//        Appointment appointment = Appointment.builder()
//                .reason(createAppointmentRequestDto.getReason())
//                .appointmentTime(createAppointmentRequestDto.getAppointmentTime())
//                .build();
//
//
//
//        return modelMapper.map(appointment, AppointmentResponseDto.class);
//    }



//    @PreAuthorize("hasRole('ADMIN') OR (hasRole('DOCTOR') AND #doctorId == authentication.principal.id)")
//    public List<AppointmentResponseDto> getAllAppointmentsOfDoctor(Long doctorId) {
//        Doctor doctor = doctorRepository.findById(doctorId).orElseThrow();
//
//        return doctor.getAppointments()
//                .stream()
//                .map(appointment -> modelMapper.map(appointment, AppointmentResponseDto.class))
//                .collect(Collectors.toList());
//    }
}