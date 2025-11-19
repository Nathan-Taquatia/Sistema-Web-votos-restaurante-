package com.trab2.trab2.controller;

import com.trab2.trab2.dto.ResultadoDTO;
import com.trab2.trab2.exception.VotoException;
import com.trab2.trab2.service.VotoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;

// Controller responsável pelas páginas principais da aplicação.
// Aqui ficam somente as rotas e o que vai para a interface;
// toda a regra pesada fica no service.
@Controller
public class VotoController {

    private final VotoService votoService;

    public VotoController(VotoService votoService) {
        this.votoService = votoService;
    }

    // Abre a página inicial com o formulário de votação.
    @GetMapping("/")
    public String index() {
        return "index";
    }

    // Recebe o envio do formulário e tenta registrar o voto.
    // Caso algo dê errado (ex: voto duplicado), devolve a mensagem na mesma página.
    @PostMapping("/votar")
    public String votar(@RequestParam String funcionario,
                        @RequestParam String restaurante,
                        Model model) {
        try {
            votoService.registrarVoto(funcionario.trim(), restaurante.trim(), LocalDate.now());
            model.addAttribute("mensagem", "Voto registrado com sucesso!");
        } catch (VotoException ex) {
            model.addAttribute("erro", ex.getMessage());
        }
        return "index";
    }

    // Página que mostra o resultado geral da votação, já agrupado e ordenado.
    @GetMapping("/resultados")
    public String resultados(Model model) {
        List<ResultadoDTO> resultados = votoService.apurarVotacao();
        model.addAttribute("resultados", resultados);
        return "resultados";
    }
}
