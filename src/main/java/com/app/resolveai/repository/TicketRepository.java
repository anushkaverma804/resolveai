package com.app.resolveai.repository;
import com.app.resolveai.entity.Ticket;
import com.app.resolveai.entity.TicketStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TicketRepository extends JpaRepository<Ticket, Long> {
    List<Ticket> findByCustomerId(Long customerId);
    List<Ticket> findByStatus(TicketStatus status);
    List<Ticket> findByAssignedAgentId(Long agentId);
}
