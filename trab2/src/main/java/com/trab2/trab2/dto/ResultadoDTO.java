package com.trab2.trab2.dto;

//pega o resultado da votação e transporta

public class ResultadoDTO {
    private String restaurante;
    private Long votos;

    public ResultadoDTO(String restaurante, Long votos) {
        this.restaurante = restaurante;
        this.votos = votos;
    }

    public String getRestaurante() { return restaurante; }
    public Long getVotos() { return votos; }
}
