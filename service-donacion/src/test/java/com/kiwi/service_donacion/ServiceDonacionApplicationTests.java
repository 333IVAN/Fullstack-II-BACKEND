package com.kiwi.service_donacion;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

import org.junit.jupiter.api.Test;

class ServiceDonacionApplicationTests {

	@Test
	void sePuedeCrearLaAplicacion() {
		assertDoesNotThrow(ServiceDonacionApplication::new);
	}

}
