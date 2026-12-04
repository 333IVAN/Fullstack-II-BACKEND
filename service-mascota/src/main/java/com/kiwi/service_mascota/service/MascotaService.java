package com.kiwi.service_mascota.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.server.ResponseStatusException;

import com.kiwi.service_mascota.model.Mascota;
import com.kiwi.service_mascota.model.UsuarioDTO;
import com.kiwi.service_mascota.repository.MascotaRepository;

@Service
public class MascotaService {
    @Autowired
    private MascotaRepository masRep;

    @Autowired
    private WebClient web;

    public List<Mascota> listarTodos() {
        return masRep.findAll();
    }

    public Mascota crear(Mascota nueva) {
        UsuarioDTO user = obtenerCoordinador(nueva.getCoordinadorId());
        nueva.setCoordinador(user);
        return masRep.save(nueva);
    }

    public Optional<Mascota> buscarPorId(Long id) {
        return masRep.findById(id);
    }

    public Mascota actualizar(Long id, Mascota datos) {
        Mascota existente = masRep.findById(id)
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "Mascota no encontrada"
            ));

        UsuarioDTO user = obtenerCoordinador(datos.getCoordinadorId());

        existente.setNombre(datos.getNombre());
        existente.setEspecie(datos.getEspecie());
        existente.setRaza(datos.getRaza());
        existente.setPeso(datos.getPeso());
        existente.setEdad(datos.getEdad());
        existente.setCoordinadorId(datos.getCoordinadorId());
        existente.setCoordinador(user);

        return masRep.save(existente);
    }

    public void eliminar(Long id) {
        if (!masRep.existsById(id)) {
            throw new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "Mascota no encontrada"
            );
        }

        masRep.deleteById(id);
    }

    private UsuarioDTO obtenerCoordinador(Long coordinadorId) {
        return web.get()
            .uri("/usuarios/{id}", coordinadorId)
            .retrieve()
            .bodyToMono(UsuarioDTO.class)
            .block();
    }
}
