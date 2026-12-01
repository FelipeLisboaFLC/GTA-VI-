package com.dest1.GTA_VI.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class GTAVI {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String personagem;
    private String missao;
    private String veiculo;
    private String arma;

    public GTAVI(int id, String personagem, String missao, String veiculo, String arma) {
        this.id = id;
        this.personagem = personagem;
        this.missao = missao;
        this.veiculo = veiculo;
        this.arma = arma;
    }

    public GTAVI(String personagem, String missao, String veiculo, String arma) {
        this.personagem = personagem;
        this.missao = missao;
        this.veiculo = veiculo;
        this.arma = arma;
    }

    public GTAVI() {
    }

    public int getId() {
        return id;
    }

    public String getPersonagem() {
        return personagem;
    }

    public void setPersonagem(String personagem) {
        this.personagem = personagem;
    }

    public String getMissao() {
        return missao;
    }

    public void setMissao(String missao) {
        this.missao = missao;
    }

    public String getVeiculo() {
        return veiculo;
    }

    public void setVeiculo(String veiculo) {
        this.veiculo = veiculo;
    }

    public String getArma() {
        return arma;
    }

    public void setArma(String arma) {
        this.arma = arma;
    }
}
