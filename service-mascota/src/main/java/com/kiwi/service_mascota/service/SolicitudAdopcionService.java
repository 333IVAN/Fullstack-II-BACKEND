package com.kiwi.service_mascota.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.kiwi.service_mascota.model.SolicitudAdopcion;
import com.kiwi.service_mascota.repository.SolicitudAdopcionRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class SolicitudAdopcionService {

    private final SolicitudAdopcionRepository repository;

    private static final List<String> ESTADOS_VALIDOS =
            List.of("Pendiente", "Aprobada", "Rechazada");

    @Transactional(readOnly = true)
    public List<SolicitudAdopcion> obtenerTodas() {
        return repository.findAll();
    }

    @Transactional(readOnly = true)
    public SolicitudAdopcion obtenerPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Solicitud de adopción no encontrada"
                ));
    }

    @Transactional(readOnly = true)
    public List<SolicitudAdopcion> obtenerPorSolicitante(Long solicitanteId) {
        return repository.findBySolicitanteId(solicitanteId);
    }

    @Transactional(readOnly = true)
    public List<SolicitudAdopcion> obtenerPorMascota(Long mascotaId) {
        return repository.findByMascotaId(mascotaId);
    }

    public SolicitudAdopcion crear(SolicitudAdopcion solicitud) {
        solicitud.setId(null);
        solicitud.setFechaSolicitud(LocalDateTime.now());
        solicitud.setEstado("Pendiente");

        return repository.save(solicitud);
    }

    public SolicitudAdopcion actualizar(Long id, SolicitudAdopcion datos) {
        SolicitudAdopcion existente = obtenerPorId(id);

        existente.setMascotaId(datos.getMascotaId());
        existente.setSolicitanteId(datos.getSolicitanteId());
        existente.setMotivo(datos.getMotivo());

        return repository.save(existente);
    }

    public SolicitudAdopcion actualizarEstado(Long id, String nuevoEstado) {
        SolicitudAdopcion solicitud = obtenerPorId(id);

        if (nuevoEstado == null || !ESTADOS_VALIDOS.contains(nuevoEstado)) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Estado no válido. Estados permitidos: Pendiente, Aprobada, Rechazada"
            );
        }

        solicitud.setEstado(nuevoEstado);

        return repository.save(solicitud);
    }

    public void eliminar(Long id) {
        SolicitudAdopcion solicitud = obtenerPorId(id);
        repository.delete(solicitud);
    }
}
