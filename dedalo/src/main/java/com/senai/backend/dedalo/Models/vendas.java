package com.senai.backend.dedalo.Models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "id_vendas")
public class vendas {
    

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_vendas")
    private Integer id;



    @Column(name = "nome_imovel")
    private  String nome;



    @Column(name = "nomecomprador")
    private Double comprador;



    @Column(name = "corretor")
    private Double corretor;



    @Column(name = "data_venda")
    private Double dataVenda;



    public vendas(Integer id, String nome, Double comprador, Double corretor, Double dataVenda) {
        this.id = id;
        this.nome = nome;
        this.comprador = comprador;
        this.corretor = corretor;
        this.dataVenda = dataVenda;
    }



    public vendas() {
    }



    public Integer getId() {
        return id;
    }



    public void setId(Integer id) {
        this.id = id;
    }



    public String getNome() {
        return nome;
    }



    public void setNome(String nome) {
        this.nome = nome;
    }



    public Double getComprador() {
        return comprador;
    }



    public void setComprador(Double comprador) {
        this.comprador = comprador;
    }



    public Double getCorretor() {
        return corretor;
    }



    public void setCorretor(Double corretor) {
        this.corretor = corretor;
    }



    public Double getDataVenda() {
        return dataVenda;
    }



    public void setDataVenda(Double dataVenda) {
        this.dataVenda = dataVenda;
    }


}
