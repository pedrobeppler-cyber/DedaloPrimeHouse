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

import com.senai.backend.dedalo.Models.vendas;


@RestController
@RequestMapping("/vendas")
public class vendasControllers {
    
    @Autowired
    private vendasControllers vendasControllers;
    

    @GetMapping("/contar_vendas")
    public Long contarVendas(){
        return vendasControllers.contarVendas();
    }
    
    @GetMapping("/buscar_vendas")
    public vendas buscarVendas(@PathVariable Integer id){
        return vendasControllers.buscarVendas(id);
    }
    
    @GetMapping("/listar_vendas")
    public List<vendas> listarVendas(){
        return vendasControllers.listarVendas();
    }

    @DeleteMapping("/deletar_venda")
    public String deleteVendas(@PathVariable Integer id){
        if (vendasControllers.deleteVendas(id) != null) {
            return "Venda deletada com sucesso";
        }
        return "Falha ao deletar a venda";
    }

    @PostMapping("/cadastrar_vendas")
    public vendas cadastrarVendas(@RequestBody vendas vendas){
        return vendasControllers.cadastrarVendas(vendas);
    }


    public String atualizarVendas(@PathVariable Integer id, @RequestBody vendas vendas){
        if (vendasControllers.atualizarVendas(id, vendas) != null) {
            return "Venda atualizada com sucesso";
        }
        return "Falha ao atualizar a venda";
    }

}
