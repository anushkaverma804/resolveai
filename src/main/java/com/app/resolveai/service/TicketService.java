package com.app.resolveai.service;
import com.app.resolveai.dto.TicketCreateRequest;
import com.app.resolveai.dto.TicketResponse;
import com.app.resolveai.dto.TicketStatusUpdateRequest;
import com.app.resolveai.entity.Priority;
import com.app.resolveai.entity.Ticket;
import com.app.resolveai.entity.TicketStatus;
import com.app.resolveai.entity.User;
import com.app.resolveai.repository.TicketRepository;
import com.app.resolveai.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TicketService {

    @Autowired
    private TicketRepository ticketRepository;

    @Autowired
    private UserRepository userRepository;

    @Transactional
    public TicketResponse createTicket(TicketCreateRequest request) {
        User customer = userRepository.findById(request.getCustomerId())
                .orElseThrow(() -> new RuntimeException("Customer not found with ID: " + request.getCustomerId()));

        Ticket ticket = Ticket.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .status(TicketStatus.OPEN)
                .priority(Priority.MEDIUM) // Default priority before AI analysis
                .customer(customer)
                .build();

        Ticket savedTicket = ticketRepository.save(ticket);

        // TODO: Trigger Async GenAI analysis step in Phase 3

        return mapToResponse(savedTicket);
    }

    @Transactional(readOnly = true)
    public List<TicketResponse> getAllTickets() {
        return ticketRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public TicketResponse getTicketById(Long id) {
        Ticket ticket = ticketRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ticket not found with ID: " + id));
        return mapToResponse(ticket);
    }

    @Transactional
    public TicketResponse updateTicketStatus(Long id, TicketStatusUpdateRequest request) {
        Ticket ticket = ticketRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ticket not found with ID: " + id));

        ticket.setStatus(request.getStatus());

        if (request.getAgentId() != null) {
            User agent = userRepository.findById(request.getAgentId())
                    .orElseThrow(() -> new RuntimeException("Agent not found with ID: " + request.getAgentId()));
            ticket.setAssignedAgent(agent);
        }

        Ticket updatedTicket = ticketRepository.save(ticket);
        return mapToResponse(updatedTicket);
    }

    // Helper method to convert Entity to Response DTO
    private TicketResponse mapToResponse(Ticket ticket) {
        return TicketResponse.builder()
                .id(ticket.getId())
                .title(ticket.getTitle())
                .description(ticket.getDescription())
                .status(ticket.getStatus())
                .priority(ticket.getPriority())
                .category(ticket.getCategory())
                .sentimentScore(ticket.getSentimentScore())
                .aiSuggestedResolution(ticket.getAiSuggestedResolution())
                .customerEmail(ticket.getCustomer() != null ? ticket.getCustomer().getEmail() : null)
                .assignedAgentEmail(ticket.getAssignedAgent() != null ? ticket.getAssignedAgent().getEmail() : null)
                .createdAt(ticket.getCreatedAt())
                .updatedAt(ticket.getUpdatedAt())
                .build();
    }
}
