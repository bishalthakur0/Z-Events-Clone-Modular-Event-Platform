package com.zevents.zevents.repository;

import com.zevents.zevents.model.Registration;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface RegistrationRepository extends JpaRepository<Registration, UUID> {
}