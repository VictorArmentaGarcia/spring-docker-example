package com.producto.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/prueba")
public class prueba {

	@GetMapping("/hola")
	public String hola() {
		return "hola";
	}
	
}
