package br.com.kauan.smartdeskai.cliente;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verifyNoInteractions;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;

class ClienteServiceTest {
    @Test
    void deveRecusarClienteSemNome(){
        ClienteRepository repository = mock(ClienteRepository.class);
        ClienteService service = new ClienteService(repository);

        assertThrows(IllegalArgumentException.class, () -> {
            service.cadastrar("", "maria@example.com", "11999990000");
        });

        verifyNoInteractions(repository);
        
    }
    @Test
    void deveCadastrarClienteComDadosValidos(){
        ClienteRepository repository = mock(ClienteRepository.class);

        ClienteService service = new ClienteService(repository);

        Cliente esperado = new Cliente(1, "Maria Silva", "maria@example.com", "11999990000");

        when(repository.salvar("Maria Silva", "maria@example.com", "11999990000"))
        .thenReturn(esperado);

        Cliente resultado = service.cadastrar("Maria Silva", "maria@example.com", "11999990000");
        assertSame(esperado, resultado);

        verify(repository).salvar("Maria Silva", "maria@example.com", "11999990000");
    }
}