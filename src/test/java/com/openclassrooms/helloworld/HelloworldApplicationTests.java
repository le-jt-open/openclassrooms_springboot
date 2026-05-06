package com.openclassrooms.helloworld;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.util.Assert;

import com.openclassrooms.helloworld.model.HelloWorld;
import com.openclassrooms.helloworld.service.BusinessService;

@SpringBootTest
class HelloworldApplicationTests {
	
	@Autowired
	BusinessService bs;

	@Test
	void contextLoads() {
	}

	@Test
	public void testGetHelloWorld() {
		String expected = "Hello World!";
		HelloWorld result = bs.getHelloWorld();
		Assert.notNull(result, "Result est null alors qu'il ne le devrait pas");
		Assert.notNull(result.getValue(), "Result.getValeur() est null alors qu'il ne le devrait pas");
		assertEquals(expected, result.getValue(), "N'est pas égal à 'Hello World' alors qu'il le devrait");
	}
}
