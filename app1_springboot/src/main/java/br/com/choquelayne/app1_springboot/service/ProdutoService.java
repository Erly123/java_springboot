package br.com.choquelayne.app1_springboot.service;

import java.util.List;
import java.util.Optional;

import org.springframework.data.repository.support.Repositories;
import org.springframework.stereotype.Service;

import br.com.choquelayne.app1_springboot.exceptions.RecursoNaoEncontradoException;
import br.com.choquelayne.app1_springboot.model.Produto;
import br.com.choquelayne.app1_springboot.repository.ProdutoRepository;

@Service
public class ProdutoService {
    
    private final ProdutoRepository produtoRepository;

    public ProdutoService(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
        
    }

    public List<Produto> listarProdutos() {
        return produtoRepository.findAll();
    }
    
    public Produto buscarPorId(Long id) {
        return produtoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Produto com ID " + id  +" nao encontrado"));
    }
    public Produto salvarProduto(Produto produto) {
        return produtoRepository.save(produto);
    }
    public void deletarProduto(Long id) {
      if(!produtoRepository.existsById(id)) {
        throw new RecursoNaoEncontradoException("Produto com ID " +id+ "nao encontrado");
      }
      produtoRepository.deleteById(id);
    }

}
