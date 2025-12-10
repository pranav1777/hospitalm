package hospital.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import hospital.Entities.Doctor;
import hospital.Repository.DoctorRepository;

import java.util.List;

@RestController
@RequestMapping("api/v1/doctors")
@RequiredArgsConstructor
public class DoctorController {

    private final DoctorRepository repo;

    @GetMapping
    public List<Doctor> list(@RequestParam(required = false) String specialization) {
        if (specialization != null) {
            return repo.findBySpecialization(specialization);
        }
        return repo.findAll();
    }

    @PostMapping
    public Doctor add(@RequestBody Doctor d) {
        return repo.save(d);
    }
}
