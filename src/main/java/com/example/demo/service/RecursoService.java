package com.example.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.model.Recurso;
import com.example.demo.repository.RecursoRepository;

@Service
public class RecursoService {

	private final RecursoRepository repo;
	
	public RecursoService(RecursoRepository repo) {
		this.repo = repo;
	}
	
	public List<Recurso> listar(){
		return repo.findAll();
	}
	
	public Recurso crear(Recurso r) {
		r.setId(null);
		return repo.save(r);
	}
	
	public Recurso buscarPorId(Long id) {
		return repo.findById(id).orElse(null);
	}
	
	public boolean eliminar(Long id) {
		if(!repo.existsById(id)) {
			return false;
		}
		
		repo.deleteById(id);
		return true;
	}
	
}
