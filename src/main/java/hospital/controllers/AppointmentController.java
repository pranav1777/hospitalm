package hospital.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import hospital.DTO.AppointmentResponse;
import hospital.Entities.Appointment;
import hospital.Services.AppointmentService;

import java.time.LocalDate;

@RestController
@RequestMapping("api/v1/appointments")
@RequiredArgsConstructor
public class AppointmentController {

    private final AppointmentService service;

    @GetMapping("/slots")
    public AppointmentResponse getSlots(
            @RequestParam Long doctorId,
            @RequestParam String date) {

        return service.getAvailableSlots(doctorId, LocalDate.parse(date));
    }

    @PostMapping
    public Appointment book(@RequestBody Appointment appt) {
        return service.bookAppointment(appt);
    }
}
