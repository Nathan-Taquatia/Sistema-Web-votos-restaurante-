package com.trab2.trab2.repository;

import com.trab2.trab2.model.Restaurante;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
// Repositório responsável por acessar e manipular dados de Funcionário no banco

public interface RestauranteRepository extends JpaRepository<Restaurante, Integer> {
    // Busca um restaurante pelo nome, ignorando maiúsculas/minúsculas

    Optional<Restaurante> findByNomeIgnoreCase(String nome);
}
