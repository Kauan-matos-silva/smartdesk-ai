package br.com.kauan.smartdeskai.cliente;

import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class ClienteService{

    private final ClienteRepository clienteRepository;

    public ClienteService(ClienteRepository clienteRepository){
        this.clienteRepository = clienteRepository;
    }

    public Cliente cadastrar(String nome, String email, String telefone){
        if (nome == null || nome.isBlank()){
            throw new IllegalArgumentException("O nome e obrigatório");
        }

        if (email == null || email.isBlank()){
            throw new IllegalArgumentException("O email e obrigatório");
        }

        if (telefone == null || telefone.isBlank()){
            throw new IllegalArgumentException("O telefone e obrigatório");
        }

        return clienteRepository.salvar(nome, email, telefone);
    }

    public List<Cliente> listarTodos(){
        return clienteRepository.listarTodos();
    }
}
