package com.example.demo.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.Usuario;
import com.example.demo.repository.UsuarioRepository;

@Service
public class UsuarioService {
	@Autowired
	private UsuarioRepository usuarioRepository;
	
	public Usuario buscarUsuarioPorId(Long id) {
		Optional<Usuario> result = usuarioRepository.findById(id);
		if(result.isPresent()) {
			return result.get();
		} else {
			throw new RuntimeException();
		}
		
	}
	
	public Usuario salvarUsuario(Usuario usuario) {
		usuarioRepository.save(usuario);
		return usuario;
	}
}
