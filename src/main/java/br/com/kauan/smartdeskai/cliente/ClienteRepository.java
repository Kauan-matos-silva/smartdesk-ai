package br.com.kauan.smartdeskai.cliente;

import org.springframework.stereotype.Repository;
import java.util.ArrayList;
import java.util .List;

@Repository
public class ClienteRepository {
    private final List<Cliente> clientes = new ArrayList<>();

    private int proximoId = 1;

    public synchronized Cliente salvar(String nome, String email, String telefone) {
        Cliente cliente = new Cliente(proximoId++, nome, email, telefone);
        clientes.add(cliente);
        return cliente;
    }

   public synchronized List<Cliente> listarTodos() {
        return List.copyOf(clientes);
    }
}