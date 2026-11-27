package com.demo;

import org.junit.jupiter.api.test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class AppTest {

	@Test
	void testAddition() {

		App app = new App();

		assertEquals(10, app.add(5, 5));

	}
}
