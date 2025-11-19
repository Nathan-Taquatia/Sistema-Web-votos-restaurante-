package com.trab2.trab2.model;

import jakarta.persistence.*;
import java.util.Objects;

// Representa um funcionário que pode votar
@Entity
// Garante que não existam dois funcionários com o mesmo nome
@Table(name = "funcionario", uniqueConstraints = @UniqueConstraint(columnNames = {"nome"}))
public class Funcionario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, length = 100)
    private String nome;

    public Funcionario() {}

    public Funcionario(String nome) {
        this.nome = nome;
    }

    public Integer getId() { return id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    // Dois funcionários são iguais se têm o mesmo ID
    @Override
    public boolean equals(Object o){
        return this == o || (o instanceof Funcionario && Objects.equals(id, ((Funcionario) o).id));
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
