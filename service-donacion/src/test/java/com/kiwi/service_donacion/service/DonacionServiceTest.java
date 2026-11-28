package com.kiwi.service_donacion.service;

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

import com.kiwi.service_donacion.model.Donacion;
import com.kiwi.service_donacion.repository.DonacionRepository;

@ExtendWith(MockitoExtension.class)
class DonacionServiceTest {

    @Mock
    private DonacionRepository donacionRepository;

    @InjectMocks
    private DonacionService donacionService;

    @Test
    @DisplayName("Test para listar donaciones")
    void listarDonacionesTest() {
        Donacion donacion = new Donacion();
        donacion.setId(1L);
        donacion.setCantidad(50L);
        donacion.setDescripcion("Donacion de alimentos");
        donacion.setFechadonacion(LocalDate.now());
        donacion.setUsuarioId(1L);
        donacion.setInsumoId(1L);
        donacion.setCampanaId(2L);

        when(donacionRepository.findAll()).thenReturn(List.of(donacion));

        List<Donacion> resultado = donacionService.listarTodos();

        assertNotNull(resultado);
        assertEquals(1, resultado.size());
        assertEquals("Donacion de alimentos", resultado.get(0).getDescripcion());
        verify(donacionRepository, times(1)).findAll();
    }
}
