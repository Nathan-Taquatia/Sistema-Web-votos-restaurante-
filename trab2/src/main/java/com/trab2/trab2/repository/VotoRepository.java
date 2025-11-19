package com.trab2.trab2.repository;

import com.trab2.trab2.dto.ResultadoDTO;
import com.trab2.trab2.model.Funcionario;
import com.trab2.trab2.model.Voto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.time.LocalDate;
import java.util.List;

// Repositório responsável por consultar e salvar votos no banco
public interface VotoRepository extends JpaRepository<Voto, Integer> {

    // Verifica se um funcionário já votou em uma data específica
    boolean existsByFuncionarioAndData(Funcionario funcionario, LocalDate data);

    // Conta os votos por restaurante e devolve um DTO com o nome e total de votos (ordenado por mais votado, DESC)
    @Query("SELECT new com.trab2.trab2.dto.ResultadoDTO(v.restaurante.nome, COUNT(v)) " +
            "FROM Voto v GROUP BY v.restaurante.nome ORDER BY COUNT(v) DESC")
    List<ResultadoDTO> contarVotosPorRestaurante();
}
