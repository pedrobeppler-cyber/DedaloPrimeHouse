package com.senai.backend.dedalo.Models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "Clientes")
public class clientes {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")    
    private Integer id;


    @Column(name = "nome_clientes")
    private String nome;

    @Column(name = "cpf_clientes")
    private Double cpfClientes;


    @Column(name = "telefone_clientes")
    private Double telefoneClientes;


    @Column(name = "email_clientes")
    private Double emailClientes;

    public clientes(){

    }

    public clientes( Integer id, String nome_clientes, Double cpfClientes, Double telefoneClientes, Double emailClientes){
    this.id = id;
    this.nome = nome_clientes;
    this.cpfClientes = cpfClientes;
    this.telefoneClientes = telefoneClientes;
    this.emailClientes = emailClientes;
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

    public Double getCpfClientes() {
        return cpfClientes;
    }

    public void setCpfClientes(Double cpfClientes) {
        this.cpfClientes = cpfClientes;
    }

    public Double getTelefoneClientes() {
        return telefoneClientes;
    }

    public void setTelefoneClientes(Double telefoneClientes) {
        this.telefoneClientes = telefoneClientes;
    }

    public Double getEmailClientes() {
        return emailClientes;
    }

    public void setEmailClientes(Double emailClientes) {
        this.emailClientes = emailClientes;
    }

    
}
