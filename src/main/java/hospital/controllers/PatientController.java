package hospital.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import hospital.Entities.Patient;
import hospital.Repository.PatientRepository;

import java.util.List;

@RestController
@RequestMapping("api/v1/patients")
@RequiredArgsConstructor
public class PatientController {

    private final PatientRepository repo;

    @PostMapping
    public Patient add(@RequestBody Patient p) {
        return repo.save(p);
    }

    @PutMapping("/{id}")
    public Patient update(@PathVariable Long id, @RequestBody Patient p) {
        p.setId(id);
        return repo.save(p);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        repo.deleteById(id);
    }

    @GetMapping
    public List<Patient> list() {
        return repo.findAll();
    }
}
