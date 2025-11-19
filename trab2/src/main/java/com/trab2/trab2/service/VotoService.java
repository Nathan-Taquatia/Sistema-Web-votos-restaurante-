package com.trab2.trab2.service;

import com.trab2.trab2.dto.ResultadoDTO;
import com.trab2.trab2.exception.VotoException;
import com.trab2.trab2.model.Funcionario;
import com.trab2.trab2.model.Restaurante;
import com.trab2.trab2.model.Voto;
import com.trab2.trab2.repository.FuncionarioRepository;
import com.trab2.trab2.repository.RestauranteRepository;
import com.trab2.trab2.repository.VotoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDate;
import java.util.List;

// Serviço responsável pelas regras da votação:
// registrar votos e apurar o resultado.
// Aqui acontecem as validações e consultas que fazem o sistema funcionar.
@Service
public class VotoService {

    private final VotoRepository votoRepo;
    private final FuncionarioRepository funcRepo;
    private final RestauranteRepository restRepo;

    public VotoService(VotoRepository votoRepo,
                       FuncionarioRepository funcRepo,
                       RestauranteRepository restRepo) {
        this.votoRepo = votoRepo;
        this.funcRepo = funcRepo;
        this.restRepo = restRepo;
    }

    // Registra o voto de um funcionário em um restaurante na data informada.
    // Caso o funcionário ou restaurante não existam, são criados automaticamente.
    // Também impede que o mesmo funcionário vote mais de uma vez no mesmo dia.
    @Transactional
    public void registrarVoto(String nomeFuncionario,
                              String nomeRestaurante,
                              LocalDate data) {

        // Busca (ou cria) o funcionário
        Funcionario funcionario = funcRepo.findByNomeIgnoreCase(nomeFuncionario)
                .orElseGet(() -> funcRepo.save(new Funcionario(nomeFuncionario)));

        // Busca (ou cria) o restaurante
        Restaurante restaurante = restRepo.findByNomeIgnoreCase(nomeRestaurante)
                .orElseGet(() -> restRepo.save(new Restaurante(nomeRestaurante)));

        // Verifica se o funcionário já votou na data
        if (votoRepo.existsByFuncionarioAndData(funcionario, data)) {
            throw new VotoException("Funcionário já votou na data " + data);
        }

        // Cria e salva o voto
        Voto voto = new Voto(data, funcionario, restaurante);
        votoRepo.save(voto);
    }

    // Faz a apuração da votação.
    // Retorna os restaurantes em ordem de mais votado para menos votado.
    @Transactional(readOnly = true)
    public List<ResultadoDTO> apurarVotacao() {
        return votoRepo.contarVotosPorRestaurante();
    }
}
