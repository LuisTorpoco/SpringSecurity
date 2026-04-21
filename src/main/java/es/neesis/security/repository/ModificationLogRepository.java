package es.neesis.security.repository;

import es.neesis.security.entities.ModificationLogEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ModificationLogRepository extends JpaRepository<ModificationLogEntity, Long> {
}