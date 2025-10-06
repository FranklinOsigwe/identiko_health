package com.mosip.authentication.repository;


import com.mosip.authentication.entity.AuditEvent;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface AuditRepository extends JpaRepository<AuditEvent, UUID> {
}

