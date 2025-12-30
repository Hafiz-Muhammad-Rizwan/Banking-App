package com.tutofox.Banking.App.DAL.DAO;

import java.util.List;

import com.tutofox.Banking.App.DAL.Entity.AuditLog;

public interface IAuditLogDAO {
	
	public void saveAuditLog(AuditLog auditLog);

	List<AuditLog> findByEntity(String entityType, Long entityId);

	List<AuditLog> findByPerformedBy(Long userId);

	List<AuditLog> findByAction(String action);

	List<AuditLog> findByEntityType(String entityType);

	List<AuditLog> searchByDetails(String keyword);

}
