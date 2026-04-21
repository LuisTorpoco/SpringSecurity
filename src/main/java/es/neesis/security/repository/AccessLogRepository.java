package es.neesis.security.repository;

import es.neesis.security.entities.AccessLogEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AccessLogRepository extends JpaRepository<AccessLogEntity, Long> {
    //aqui se podría añadir métodos de búsqueda si quisieras filtrar por usuario en el futuro
}