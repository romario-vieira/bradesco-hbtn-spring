package com.example.demo.service;

import com.example.demo.model.Produto;
import org.springframework.stereotype.Service;


import java.util.ArrayList;
import java.util.List;
import java.util.Optional;


@Service
public class ProdutoService {
    private List<Produto> produtos = new ArrayList<>();
    private Long contadorId = 1L;


    public List<Produto> listarProdutos() {
        // implemente aqui
    	return produtos;
    }


    public Produto adicionarProduto(Produto produto) {
        // implemente aqui
    	produto.setId(contadorId);
    	produtos.add(produto);
    	return produto;
    }


    public Produto atualizarProduto(Long id, Produto produtoAtualizado) {
        // implemente aqui
    	
    	Optional<Produto> retorno = produtos.stream().filter(p -> p.getId().equals(id)).findFirst()
    			.map(p -> {
    				p.setNome(produtoAtualizado.getNome());
    				p.setPreco(produtoAtualizado.getPreco());
    				return p;
    			});
    	return retorno.get();
    }

    public boolean deletarProduto(Long id) {
        // implemente aqui
    	return produtos.removeIf(p -> p.getId().equals(id));
    		
    }
}
