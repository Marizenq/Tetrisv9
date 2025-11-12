package tetris.domain;

import java.io.Serializable;
import java.util.UUID;

public class Jogador implements Serializable {
    private static final long serialVersionUID = 1L;
    private final UUID id;
    private String nome;

    // Construtor padrão: cria novo ID aleatório (para novos jogadores)
    public Jogador(String nome) {
        this.id = UUID.randomUUID();
        this.nome = nome;
    }

    // Construtor adicional: usado quando já existe um ID (vindo do banco)
    public Jogador(String nome, UUID id) {
        this.id = id;
        this.nome = nome;
    }

    public UUID getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    @Override
    public String toString() {
        return "Jogador{id=" + id + ", nome='" + nome + "'}";
    }
}