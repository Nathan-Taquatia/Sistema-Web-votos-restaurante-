package com.trab2.trab2.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.Objects;

// Representa um voto feito por um funcionário em um restaurante
@Entity
// Garante que só exista 1 voto por funcionário por dia
@Table(name = "voto", uniqueConstraints = @UniqueConstraint(columnNames = {"data", "id_funcionario"}))
public class Voto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    // Identificador único do voto
    private Integer id;

    @Column(nullable = false)
    // Data em que o voto foi realizado
    private LocalDate data;

    @ManyToOne(optional = false, cascade = CascadeType.PERSIST)
    @JoinColumn(name = "id_funcionario", nullable = false)
    // Funcionário que fez o voto
    private Funcionario funcionario;

    @ManyToOne(optional = false, cascade = CascadeType.PERSIST)
    @JoinColumn(name = "id_restaurante", nullable = false)
    // Restaurante escolhido no voto
    private Restaurante restaurante;

    // Construtor padrão exigido pelo JPA
    public Voto() {}

    // Construtor usado ao registrar um voto novo
    public Voto(LocalDate data, Funcionario funcionario, Restaurante restaurante) {
        this.data = data;
        this.funcionario = funcionario;
        this.restaurante = restaurante;
    }

    public Integer getId() { return id; }
    public LocalDate getData() { return data; }
    public Funcionario getFuncionario() { return funcionario; }
    public Restaurante getRestaurante() { return restaurante; }

    // Dois votos são iguais se têm o mesmo ID
    @Override
    public boolean equals(Object o){
        return this == o || (o instanceof Voto && Objects.equals(id, ((Voto) o).id));
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
