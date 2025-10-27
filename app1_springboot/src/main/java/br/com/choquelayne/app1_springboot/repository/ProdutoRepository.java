package br.com.choquelayne.app1_springboot.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import br.com.choquelayne.app1_springboot.model.Produto;

@Repository
public interface ProdutoRepository extends JpaRepository<Produto, Long>{

}
