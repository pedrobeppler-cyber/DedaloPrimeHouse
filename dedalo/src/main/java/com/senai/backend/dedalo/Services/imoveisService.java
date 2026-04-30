package com.senai.backend.dedalo.Services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.senai.backend.dedalo.Models.imoveis;
import com.senai.backend.dedalo.repositories.imovelRepository;

@Service
public class imoveisService {
    
    @Autowired
    private imovelRepository imovelRepository;

    public Long contarImoveis(){
        return imovelRepository.count();
    }
    public imoveis buscarImoveis(Integer id){
        return imovelRepository.findById(id).get();
    }
    public List<imoveis> listarImoveis(){
        return imovelRepository.findAll();
    }
    public Boolean deletarImoveis(Integer id){
        if (imovelRepository.existsById(id)) {
            imovelRepository.deleteById(id);
            return true;
        }
        return false;
    }
    public imoveis cadastrarImoveis(imoveis imoveis){
        return imovelRepository.save(imoveis);
    }
    public imoveis atualizarImoveis(Integer id, imoveis imoveis){
        imoveis imoveisRecuperado = buscarImoveis(id);
        if (imoveisRecuperado != null) {
            imoveisRecuperado.setId(id);
            if (imoveis.getProprietario() != null) {
                imoveisRecuperado.setProprietario(imoveis.getProprietario());
            }
            return imoveisRecuperado.save(imoveisRecuperado);
        }
        return null;
    }
}
