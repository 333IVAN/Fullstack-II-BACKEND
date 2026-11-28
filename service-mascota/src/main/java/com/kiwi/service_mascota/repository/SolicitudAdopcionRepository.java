package com.kiwi.service_mascota.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.kiwi.service_mascota.model.SolicitudAdopcion;

@Repository
public interface SolicitudAdopcionRepository
        extends JpaRepository<SolicitudAdopcion, Long> {

    List<SolicitudAdopcion> findBySolicitanteId(Long solicitanteId);

    List<SolicitudAdopcion> findByMascotaId(Long mascotaId);
}
