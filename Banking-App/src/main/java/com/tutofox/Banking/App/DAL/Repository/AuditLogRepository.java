package com.tutofox.Banking.App.DAL.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.tutofox.Banking.App.DAL.Entity.AuditLog;

@Repository

public interface AuditLogRepository extends JpaRepository<AuditLog, Long> {

	@Query(value = "SELECT * FROM audit_logs WHERE entity_type = :entityType AND entity_id = :entityId ORDER BY timestamp DESC", nativeQuery = true)
	List<AuditLog> findByEntity(@Param("entityType") String entityType, @Param("entityId") Long entityId);

	/*
	 * ========================= FIND BY USER =========================
	 */

	@Query(value = "SELECT * FROM audit_logs WHERE performed_by = :userId ORDER BY timestamp DESC", nativeQuery = true)
	List<AuditLog> findByPerformedBy(@Param("userId") Long userId);

	/*
	 * ========================= FIND BY ACTION =========================
	 */

	@Query(value = "SELECT * FROM audit_logs WHERE action = :action ORDER BY timestamp DESC", nativeQuery = true)
	List<AuditLog> findByAction(@Param("action") String action);

	/*
	 * ========================= FIND BY ENTITY TYPE =========================
	 */

	@Query(value = "SELECT * FROM audit_logs WHERE entity_type = :entityType ORDER BY timestamp DESC", nativeQuery = true)
	List<AuditLog> findByEntityType(@Param("entityType") String entityType);

	/*
	 * ========================= SEARCH / FILTER =========================
	 */

	@Query(value = """
			SELECT * FROM audit_logs
			WHERE details LIKE %:keyword%
			ORDER BY timestamp DESC
			""", nativeQuery = true)
	List<AuditLog> searchByDetails(@Param("keyword") String keyword);
}
