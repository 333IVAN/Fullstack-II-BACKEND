package com.kiwi.service_eventos.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.kiwi.service_eventos.model.Campania;
import com.kiwi.service_eventos.repository.CampaniaRepository;

@ExtendWith(MockitoExtension.class)
class CampaniaServiceTest {

    @Mock
    private CampaniaRepository campaniaRepository;

    @InjectMocks
    private CampaniaService campaniaService;

    @Test
    @DisplayName("Test para listar campanias")
    void listarCampaniasTest() {
        Campania campania = new Campania();
        campania.setId(1L);
        campania.setDescripcion("Campania invierno");
        campania.setFechaIni(LocalDate.now());
        campania.setFechaFin(LocalDate.now().plusDays(30));
        campania.setIdAdministrador(1L);
        campania.setIdCoordinador1(2L);

        when(campaniaRepository.findAll()).thenReturn(List.of(campania));

        List<Campania> resultado = campaniaService.listarTodos();

        assertNotNull(resultado);
        assertEquals(1, resultado.size());
        assertEquals("Campania invierno", resultado.get(0).getDescripcion());
        verify(campaniaRepository, times(1)).findAll();
    }
}
