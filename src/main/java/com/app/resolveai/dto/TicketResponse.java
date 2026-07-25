package com.app.resolveai.dto;
import com.app.resolveai.entity.Priority;
import com.app.resolveai.entity.TicketStatus;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Builder
public class TicketResponse {
    private Long id;
    private String title;
    private String description;
    private TicketStatus status;
    private Priority priority;
    private String category;
    private Double sentimentScore;
    private String aiSuggestedResolution;
    private String customerEmail;
    private String assignedAgentEmail;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}