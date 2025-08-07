package com.zevents.zevents.repository;

import com.zevents.zevents.model.TicketType;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface TicketTypeRepository extends JpaRepository<TicketType, UUID> {
}