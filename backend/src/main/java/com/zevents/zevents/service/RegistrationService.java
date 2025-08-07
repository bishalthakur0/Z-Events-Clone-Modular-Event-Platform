package com.zevents.zevents.service;

import com.zevents.zevents.model.Registration;
import com.zevents.zevents.repository.RegistrationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class RegistrationService {

    @Autowired
    private RegistrationRepository registrationRepository;

    public List<Registration> getAllRegistrations() {
        return registrationRepository.findAll();
    }

    public Optional<Registration> getRegistrationById(UUID id) {
        return registrationRepository.findById(id);
    }

    public Registration createRegistration(Registration registration) {
        registration.setRegistrationTime(LocalDateTime.now());
        return registrationRepository.save(registration);
    }

    public Registration updateRegistration(UUID id, Registration registrationDetails) {
        Registration registration = registrationRepository.findById(id).orElseThrow(() -> new RuntimeException("Registration not found"));
        registration.setUser(registrationDetails.getUser());
        registration.setEvent(registrationDetails.getEvent());
        registration.setRegistrationTime(registrationDetails.getRegistrationTime());
        registration.setStatus(registrationDetails.getStatus());
        return registrationRepository.save(registration);
    }

    public void deleteRegistration(UUID id) {
        registrationRepository.deleteById(id);
    }
}