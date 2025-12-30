package com.tutofox.Banking.App.DTO;

import java.time.LocalDateTime;

public class AuditLogResponseDTO {

	private Long id;
    private String entityType;
    private Long entityId;
    private String action;
    private Long performedBy;
    private String details;
    private LocalDateTime timestamp;

    // ===== Getters =====

    public Long getId() {
        return id;
    }

    public String getEntityType() {
        return entityType;
    }

    public Long getEntityId() {
        return entityId;
    }

    public String getAction() {
        return action;
    }

    public Long getPerformedBy() {
        return performedBy;
    }

    public String getDetails() {
        return details;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    // ===== Setters =====

    public void setId(Long id) {
        this.id = id;
    }

    public void setEntityType(String entityType) {
        this.entityType = entityType;
    }

    public void setEntityId(Long entityId) {
        this.entityId = entityId;
    }

    public void setAction(String action) {
        this.action = action;
    }

    public void setPerformedBy(Long performedBy) {
        this.performedBy = performedBy;
    }

    public void setDetails(String details) {
        this.details = details;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }
}
