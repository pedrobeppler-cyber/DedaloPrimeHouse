package com.senai.backend.dedalo.Models;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;

public class imoveis {
    

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;


    @Column(name = "valor_imovel")
    private Double valorImovel;


    @Column(name = "bairro_imovel")
    private String bairroImovel;


    @JoinColumn(name = "proprietario")
    private List<clientes> proprietario;
    

    public imoveis(){

    }
    public imoveis(Integer id, Double valorImovel, String bairroImovel, List<clientes> proprietario){
        this.id = id;
        this.valorImovel = valorImovel;
        this.bairroImovel = bairroImovel;
        this.proprietario = proprietario;
    }
    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public Double getValorImovel() {
        return valorImovel;
    }
    public void setValorImovel(Double valorImovel) {
        this.valorImovel = valorImovel;
    }
    public String getBairroImovel() {
        return bairroImovel;
    }
    public void setBairroImovel(String bairroImovel) {
        this.bairroImovel = bairroImovel;
    }
    public List<clientes> getProprietario() {
        return proprietario;
    }
    public void setProprietario(List<clientes> proprietario) {
        this.proprietario = proprietario;
    }
    public imoveis save(imoveis imoveisRecuperado) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'save'");
    }
    

}
