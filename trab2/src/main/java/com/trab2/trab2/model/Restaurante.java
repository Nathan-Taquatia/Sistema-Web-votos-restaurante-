package com.trab2.trab2.model;

import jakarta.persistence.*;
import java.util.Objects;

//entidade que representa um restaurante
@Entity
// Garante que não existam dois restaurantes com o mesmo nome

@Table(name = "restaurante", uniqueConstraints = @UniqueConstraint(columnNames = {"nome"}))
public class Restaurante {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, length = 100)
    private String nome;

    public Restaurante() {}

    public Restaurante(String nome) { this.nome = nome; }

    public Integer getId() { return id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    // Dois restaurantes são iguais se têm o mesmo ID

    @Override
    public boolean equals(Object o){
        return this == o || (o instanceof Restaurante && Objects.equals(id, ((Restaurante) o).id));
    }

    @Override
    public int hashCode() { return Objects.hashCode(id); }
}
