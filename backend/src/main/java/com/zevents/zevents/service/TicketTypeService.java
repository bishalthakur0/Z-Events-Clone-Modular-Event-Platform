package com.zevents.zevents.service;

import com.zevents.zevents.model.TicketType;
import com.zevents.zevents.repository.TicketTypeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class TicketTypeService {

    @Autowired
    private TicketTypeRepository ticketTypeRepository;

    public List<TicketType> getAllTicketTypes() {
        return ticketTypeRepository.findAll();
    }

    public Optional<TicketType> getTicketTypeById(UUID id) {
        return ticketTypeRepository.findById(id);
    }

    public TicketType createTicketType(TicketType ticketType) {
        return ticketTypeRepository.save(ticketType);
    }

    public TicketType updateTicketType(UUID id, TicketType ticketTypeDetails) {
        TicketType ticketType = ticketTypeRepository.findById(id).orElseThrow(() -> new RuntimeException("TicketType not found"));
        ticketType.setEvent(ticketTypeDetails.getEvent());
        ticketType.setName(ticketTypeDetails.getName());
        ticketType.setPrice(ticketTypeDetails.getPrice());
        ticketType.setQuantityAvailable(ticketTypeDetails.getQuantityAvailable());
        ticketType.setQuantitySold(ticketTypeDetails.getQuantitySold());
        return ticketTypeRepository.save(ticketType);
    }

    public void deleteTicketType(UUID id) {
        ticketTypeRepository.deleteById(id);
    }
}