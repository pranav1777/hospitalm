package hospital.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import hospital.Entities.Doctor;

import java.util.List;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {
    List<Doctor> findBySpecialization(String specialization);
}
