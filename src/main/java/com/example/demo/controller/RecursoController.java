package com.example.demo.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.model.Recurso;
import com.example.demo.service.RecursoService;

@RestController
@RequestMapping("api/recursos")
public class RecursoController {

	private final RecursoService service;
	
	public RecursoController(RecursoService service) {
		this.service = service;
	}
	
	@GetMapping
	public List<Recurso> listar(){
		return service.listar();
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Recurso> buscar(@PathVariable Long id){
		Recurso r = service.buscarPorId(id);
		if(r == null) {
			return ResponseEntity.notFound().build();
		}
		return ResponseEntity.ok(r);
	}
	
	@PostMapping
	public ResponseEntity<Recurso> crear(@RequestBody Recurso recurso){
		Recurso creado = service.crear(recurso);
		return ResponseEntity.ok(creado);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> eliminar(@PathVariable Long id){
		if(!service.eliminar(id)) {
			return ResponseEntity.notFound().build();
		}
		return ResponseEntity.noContent().build();
	}
	
}
