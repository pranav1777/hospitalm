package hospital.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import hospital.Entities.Patient;

public interface PatientRepository extends JpaRepository<Patient, Long> {
}
