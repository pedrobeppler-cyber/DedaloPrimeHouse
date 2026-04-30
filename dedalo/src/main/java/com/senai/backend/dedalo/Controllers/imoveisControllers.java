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

import com.senai.backend.dedalo.Models.imoveis;
import com.senai.backend.dedalo.Services.imoveisService;



@RestController
@RequestMapping("/imoveis")
public class imoveisControllers {
    
    @Autowired
    private imoveisService imoveisService;

    @GetMapping("/contar_imoveis")
    public Long contarImoveis(){
        return imoveisService.contarImoveis();
    }
    @GetMapping("/buscar_imoveis")
    public imoveis buscarImoveis(@PathVariable Integer id){
        return imoveisService.buscarImoveis(id);
    }
    @GetMapping("/listar_imoveis")
    public List<imoveis> listarImoveis(){
        return imoveisService.listarImoveis();
    }
    @DeleteMapping("deletar_imovel/{id}")
    public String deletarImoveis(@PathVariable Integer id){
        if (imoveisService.deletarImoveis(id)) {
            return "Imovel excluido com sucesso";
        }
        return "Falha na exclusão do imovel";
    }
    @PostMapping("/salvar_imovel")
    public imoveis cadastrarImoveis(@RequestBody imoveis imoveis){
        return imoveisService.cadastrarImoveis(imoveis);
    }
    @PostMapping("/atualizar_imovel/{id}")
    public String atualizarImoveis(@PathVariable Integer id, @RequestBody imoveis imoveis){
        if (imoveisService.atualizarImoveis(id, imoveis) != null) {
            return "Imovel atualizado com sucesso";
        }
        return "Falha na atualização do imovel";
    }
}
