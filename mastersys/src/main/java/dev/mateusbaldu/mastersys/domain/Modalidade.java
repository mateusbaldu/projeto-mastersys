package dev.mateusbaldu.mastersys.domain;

import jakarta.persistence.*;

@Entity
@Table(name = "modalidades")
public class Modalidade {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "ativa")
    private boolean ativo = true;

    public Modalidade(Long id, boolean ativo) {
        this.id = id;
        this.ativo = ativo;
    }

    public Modalidade() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }
}
