package com.senai.backend.dedalo.Controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.senai.backend.dedalo.Models.corretores;

@RestController
@RequestMapping("corretores")
public class corretoresControllers {
    
    @Autowired
    private corretoresControllers corretoresControllers;


    @GetMapping("/contar_corretores")
    public Long contarCorretores(){
        return corretoresControllers.contarCorretores();
    }

    @GetMapping("/buscar_corretores")
    public corretores buscarCorretores(@PathVariable Integer id){
        return corretoresControllers.buscarCorretores(id);
    }

    @GetMapping("/listar_corretores")
    public List<corretores> listaCorretores(){
        return corretoresControllers.listaCorretores();
    }

    @DeleteMapping("/deletar_corretores")
    public String deletarCorretores(@PathVariable Integer id){
        if (corretoresControllers.deletarCorretores(id) != null) {
            return "Corretor excluido com sucesso";
        }
        return "Falha na exclusão do corretor";
    }


    @PostMapping("/salvar_corretores")
    public corretores cadastraCorretores(@RequestBody corretores corretores){
        return corretoresControllers.cadastraCorretores(corretores);
    }


    public String atualizarCorretores(@PathVariable Integer id, @RequestBody corretores corretores){
        if (corretoresControllers.atualizarCorretores(id, corretores) != null) {
            return "Corretor atualizado com sucesso";
        }
        return "Falha na atualização do corretor";

    }
}
