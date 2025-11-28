package com.example.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.model.Usuario;
import com.example.demo.repository.UsuarioRepository;

@Service
public class UsuarioService {

	private final UsuarioRepository repo;
	
	public UsuarioService(UsuarioRepository repo) {
		this.repo = repo;
	}
	
	public List<Usuario> listar(){
		return repo.findAll();
	}
	
	public Usuario crear(Usuario u) {
		u.setId(null);
		return repo.save(u);
	}
	
	public Usuario buscarPorId(Long id) {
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
