package com.senai.backend.dedalo.Services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.senai.backend.dedalo.Models.clientes;
import com.senai.backend.dedalo.repositories.ClientesRepository;

@Service
public class ClientesService {
    
    @Autowired
    private ClientesRepository clientesRepository;

    public Long contarClientes(){
        return clientesRepository.count();
    }
    public clientes buscarClientes(Integer id){
        return clientesRepository.findById(id).get();
    }
    public List<clientes> listarClientes(){
        return clientesRepository.findAll();
    }
    public Boolean deletarClientes(Integer id){
        if (clientesRepository.existsById(id)) {
            clientesRepository.deleteById(id);
            return true;
        }
        return false;
    }
    public clientes cadastrarClientes(clientes clientes){
        return clientesRepository.save(clientes);
    }
    public clientes atualizarClientes(Integer id, clientes clientes){
        clientes clientesRecuperado = buscarClientes(id);
        if (clientesRecuperado != null) {
            clientesRecuperado.setId(id);
            if (clientes.getNome() != null) {
                clientesRecuperado.setNome(clientes.getNome());
            }
            if (clientes.getCpfClientes() != null) {
                clientesRecuperado. setCpfClientes(clientes.getCpfClientes());
            }
            return clientesRepository.save(clientesRecuperado);
        }
        return null;
    }
}
