package com.tutofox.Banking.App.DAL.DAO;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.tutofox.Banking.App.DAL.Entity.AuditLog;
import com.tutofox.Banking.App.DAL.Repository.AuditLogRepository;

@Component
public class AuditLogDAO implements IAuditLogDAO {

	@Autowired
	private AuditLogRepository auditLogRepository;
	
	@Override
	public void saveAuditLog(AuditLog auditLog) {
		auditLogRepository.save(auditLog);
	}
	@Override
	public List<AuditLog> findByEntity(String entityType, Long entityId) {
		return auditLogRepository.findByEntity(entityType, entityId);
	}

	@Override
	public List<AuditLog> findByPerformedBy(Long userId) {
		return auditLogRepository.findByPerformedBy(userId);
	}

	@Override
	public List<AuditLog> findByAction(String action) {
		return auditLogRepository.findByAction(action);
	}

	@Override
	public List<AuditLog> findByEntityType(String entityType) {
		return auditLogRepository.findByEntityType(entityType);
	}

	@Override
	public List<AuditLog> searchByDetails(String keyword) {
		return auditLogRepository.searchByDetails(keyword);
	}

}
