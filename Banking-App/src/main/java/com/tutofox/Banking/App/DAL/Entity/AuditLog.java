package com.tutofox.Banking.App.DAL.Entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

@Entity
@Table(name = "audit_logs")
public class AuditLog {

	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    @Column(name = "entity_type", nullable = false, length = 50)
	    private String entityType;

	    @Column(name = "entity_id", nullable = false)
	    private Long entityId;

	    @Column(nullable = false, length = 50)
	    private String action;

	    @Column(name = "performed_by")
	    private Long performedBy;

	    @Column(columnDefinition = "TEXT")
	    private String details;

	    @Column(nullable = false, updatable = false)
	    private LocalDateTime timestamp;

	    @PrePersist
	    protected void onCreate() {
	        timestamp = LocalDateTime.now();
	    }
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
	    public void setEntityId(Long entity) {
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
