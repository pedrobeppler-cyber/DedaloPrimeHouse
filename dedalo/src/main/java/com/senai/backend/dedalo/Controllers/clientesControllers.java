package main.java.com.senai.backend.dedalo.Controllers;

import main.java.com.senai.backend.dedalo.Models.clientes;
import main.java.com.senai.backend.dedalo.Services.clientesServise;

@RestController
@RequestMapping("/clientes")
public class clientesControllers {
    
    @Autowired
    private clientesServise clientesServise;

    @GetMapping("/contar_clientes")
    public Long contarClientes(){
        return clientesServise.contarClientes();
    }
    @GetMapping("/buscar_clientes")
    public clientes buscarClientes(@PathVariable Integer id){
        return clientesServise.buscarClientes(id);
    }
    @GetMapping("/listar_clientes")
    public List<clientes> listarClientes(){
        return clientesServise.listarClientes();
    }
    @DeleteMapping("/deletar_clientes")
    public String deleteClientes(@PathVariable Integer id){
        if (clientesServise.deletarClientes(id)) {
            return "Cliente deletado com sucesso";
        }
        return "Falha ao deletar o cliente";
    }
    @PostMapping("/salvar_cliente")
    public clientes cadastrarClientes(@RequestBody clientes clientes){
        return clientesServise.cadastrarClientes(clientes);
    }

    @PostMapping("/atualizar_cliente/{id}")
    public String atualizarClientes(@PathVariable Integer id, @RequestBody clientes clientes){
        if (clientesServise.atualizarClientes(id, clientes) != null) {
            return "Cliente atualizado com sucesso";
        }
        return "Falha ao atualizar o cliente";
    }

}
