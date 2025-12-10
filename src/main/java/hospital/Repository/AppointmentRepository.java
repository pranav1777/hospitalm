package hospital.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import hospital.Entities.Appointment;

import java.time.LocalDate;
import java.util.List;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {

    List<Appointment> findByDoctorIdAndDate(Long doctorId, LocalDate date);
}
