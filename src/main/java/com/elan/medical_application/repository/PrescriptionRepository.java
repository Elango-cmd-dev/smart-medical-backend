package com.elan.medical_application.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

import com.elan.medical_application.model.Patient;
import com.elan.medical_application.model.Prescription;

public interface PrescriptionRepository extends JpaRepository<Prescription, Long> {
    List<Prescription> findByDoctorId(Long doctorId);
    List<Prescription> findByPatientId(Long patientId);
	List<Prescription> findByPatient(Patient patient);
}
