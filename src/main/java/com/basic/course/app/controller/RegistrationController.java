package com.basic.course.app.controller;

import com.basic.course.app.dto.RegistrationRequestDTO;
import com.basic.course.app.dto.RegistrationResponseDTO;
import com.basic.course.app.service.RegistrationService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/registrations")
@CrossOrigin(origins = "http://localhost:3000")
public class RegistrationController {

    @Autowired
    private RegistrationService registrationService;

    @PostMapping
    public ResponseEntity<RegistrationResponseDTO> registerStudent(
            @Valid @RequestBody RegistrationRequestDTO request) {
        RegistrationResponseDTO created = registrationService.registerStudentToCourse(request);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<RegistrationResponseDTO>> getAllRegistrations() {
        List<RegistrationResponseDTO> registrations = registrationService.getAllRegistrations();
        return ResponseEntity.ok(registrations);
    }

    @GetMapping("/{id}")
    public ResponseEntity<RegistrationResponseDTO> getRegistrationById(@PathVariable Long id) {
        RegistrationResponseDTO registration = registrationService.getRegistrationById(id);
        return ResponseEntity.ok(registration);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<RegistrationResponseDTO> updateRegistrationStatus(
            @PathVariable Long id,
            @RequestBody Map<String, String> updates) {
        String status = updates.get("status");
        String grade = updates.get("grade");
        RegistrationResponseDTO updated = registrationService.updateRegistrationStatus(id, status, grade);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRegistration(@PathVariable Long id) {
        registrationService.deleteRegistration(id);
        return ResponseEntity.noContent().build();
    }
}