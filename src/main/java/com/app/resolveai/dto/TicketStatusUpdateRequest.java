package com.app.resolveai.dto;
import com.app.resolveai.entity.TicketStatus;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TicketStatusUpdateRequest {

    @NotNull(message = "Status cannot be null")
    private TicketStatus status;

    private Long agentId; // Optional: ID of agent taking responsibility
}
