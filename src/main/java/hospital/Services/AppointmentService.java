package hospital.Services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import hospital.DTO.AppointmentResponse;
import hospital.Entities.Appointment;
import hospital.Entities.Doctor;
import hospital.Repository.AppointmentRepository;
import hospital.Repository.DoctorRepository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AppointmentService {

        private final AppointmentRepository appointmentRepo;
        private final DoctorRepository doctorRepo;

        public AppointmentResponse getAvailableSlots(Long doctorId, LocalDate date) {

                Doctor doctor = doctorRepo.findById(doctorId)
                                .orElseThrow(() -> new RuntimeException("Doctor Not Found"));

                List<LocalTime> fullSlots = Arrays.asList(
                                LocalTime.of(9, 0),
                                LocalTime.of(10, 0),
                                LocalTime.of(11, 0),
                                LocalTime.of(12, 0),
                                LocalTime.of(14, 0),
                                LocalTime.of(15, 0),
                                LocalTime.of(16, 0));

                List<Appointment> booked = appointmentRepo.findByDoctorIdAndDate(doctorId, date);

                Set<LocalTime> bookedTimes = booked.stream()
                                .map(Appointment::getTime)
                                .collect(Collectors.toSet());

                List<String> available = fullSlots.stream()
                                .filter(t -> !bookedTimes.contains(t))
                                .map(t -> t.toString())
                                .collect(Collectors.toList());

                AppointmentResponse response = new AppointmentResponse();
                response.setDoctorName(doctor.getName());
                response.setSpecialization(doctor.getSpecialization());
                response.setAvailableSlots(available);

                return response;
        }

        public Appointment bookAppointment(Appointment appt) {

                List<Appointment> booked = appointmentRepo.findByDoctorIdAndDate(appt.getDoctorId(), appt.getDate());

                boolean alreadyBooked = booked.stream()
                                .anyMatch(a -> a.getTime().equals(appt.getTime()));

                if (alreadyBooked) {
                        throw new RuntimeException("Slot Already Booked");
                }

                return appointmentRepo.save(appt);
        }
}
