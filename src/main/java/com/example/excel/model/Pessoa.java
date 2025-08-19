package com.example.excel.model;



import jakarta.persistence.*;

@Entity
public class Pessoa {


 @Id
    private Long id;

    private String nome;
    private int idade;

    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public int getIdade() { return idade; }
    public void setIdade(int idade) { this.idade = idade; }
}
