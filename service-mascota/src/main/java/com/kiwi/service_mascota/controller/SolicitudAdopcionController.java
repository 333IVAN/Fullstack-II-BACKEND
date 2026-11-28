package com.kiwi.service_mascota.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.kiwi.service_mascota.model.SolicitudAdopcion;
import com.kiwi.service_mascota.service.SolicitudAdopcionService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/mascotas/solicitudes-adopcion")
@RequiredArgsConstructor
public class SolicitudAdopcionController {

    private final SolicitudAdopcionService service;

    @GetMapping
    public ResponseEntity<List<SolicitudAdopcion>> obtenerTodas() {
        return ResponseEntity.ok(service.obtenerTodas());
    }

    @GetMapping("/{id}")
    public ResponseEntity<SolicitudAdopcion> obtenerPorId(
            @PathVariable Long id) {
        return ResponseEntity.ok(service.obtenerPorId(id));
    }

    @GetMapping("/solicitante/{solicitanteId}")
    public ResponseEntity<List<SolicitudAdopcion>> obtenerPorSolicitante(
            @PathVariable Long solicitanteId) {
        return ResponseEntity.ok(
                service.obtenerPorSolicitante(solicitanteId)
        );
    }

    @GetMapping("/mascota/{mascotaId}")
    public ResponseEntity<List<SolicitudAdopcion>> obtenerPorMascota(
            @PathVariable Long mascotaId) {
        return ResponseEntity.ok(
                service.obtenerPorMascota(mascotaId)
        );
    }

    @PostMapping
    public ResponseEntity<SolicitudAdopcion> crear(
            @Valid @RequestBody SolicitudAdopcion solicitud) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(service.crear(solicitud));
    }

    @PutMapping("/{id}")
    public ResponseEntity<SolicitudAdopcion> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody SolicitudAdopcion solicitud) {
        return ResponseEntity.ok(service.actualizar(id, solicitud));
    }

    @PatchMapping("/{id}/estado")
    public ResponseEntity<SolicitudAdopcion> actualizarEstado(
            @PathVariable Long id,
            @RequestParam String estado) {
        return ResponseEntity.ok(
                service.actualizarEstado(id, estado)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
