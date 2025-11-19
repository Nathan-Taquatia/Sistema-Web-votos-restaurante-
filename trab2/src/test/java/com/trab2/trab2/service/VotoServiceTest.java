package com.trab2.trab2.service;

import com.trab2.trab2.exception.VotoException;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class VotoServiceTest {

    @Autowired
    private VotoService votoService;


    //funciona
    @Test
    void naoDevePermitirVotoDuplicadoNoMesmoDia() {
        String funcionario = "TesteUser";
        String restaurante = "Rest1";
        LocalDate hoje = LocalDate.now();

        votoService.registrarVoto(funcionario, restaurante, hoje);

        assertThrows(VotoException.class,
                () -> votoService.registrarVoto(funcionario, restaurante, hoje));
    }
}
