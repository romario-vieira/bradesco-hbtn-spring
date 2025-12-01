package com.example.demo.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import com.example.demo.model.Usuario;
import com.example.demo.repository.UsuarioRepository;

public class UsuarioServiceTest {
	
	@Mock
	private UsuarioRepository usuarioRepository;
	
	@InjectMocks
	private UsuarioService usuarioService;
	
	@BeforeEach
	public void setup() {
		MockitoAnnotations.openMocks(this);
	}
	
	@Test
	void deveRetornarUsuarioQuandoIdExistir() {
		
		Usuario usuario = new Usuario(Long.valueOf(1), "Joao", "joao@gmail.com");
		when(usuarioRepository.findById(anyLong())).thenReturn(Optional.of(usuario));
		Usuario retorno = usuarioService.buscarUsuarioPorId(Long.valueOf(1));
		assertNotNull(retorno);
		assertEquals(usuario, retorno);
	}
	
	@Test
	void deveLancarExcecaoQuandoUsuarioNaoExistir() {
		when(usuarioRepository.findById(anyLong())).thenReturn(Optional.empty());
		assertThrows(RuntimeException.class, () -> usuarioService.buscarUsuarioPorId(Long.valueOf(1)));
	}
	
	@Test
	void deveSalvarUsuarioComSucesso() {
		Usuario usuario = new Usuario(Long.valueOf(1), "Joao", "joao@gmail.com");
		Usuario retorno = usuarioService.salvarUsuario(usuario);
		
		assertNotNull(retorno);
		assertEquals(usuario, retorno);
	}
}
