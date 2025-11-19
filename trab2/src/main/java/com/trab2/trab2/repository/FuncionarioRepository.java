package com.trab2.trab2.repository;

import com.trab2.trab2.model.Funcionario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

// Repositório responsável por acessar e manipular dados de Funcionário no banco
public interface FuncionarioRepository extends JpaRepository<Funcionario, Integer> {

    // Busca um funcionário pelo nome, ignorando maiúsculas/minúsculas
    Optional<Funcionario> findByNomeIgnoreCase(String nome);
}
