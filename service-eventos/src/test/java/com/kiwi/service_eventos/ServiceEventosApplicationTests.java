package com.kiwi.service_eventos;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

import org.junit.jupiter.api.Test;

class ServiceEventosApplicationTests {

	@Test
	void sePuedeCrearLaAplicacion() {
		assertDoesNotThrow(ServiceEventosApplication::new);
	}

}
