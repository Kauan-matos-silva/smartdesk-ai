package br.com.kauan.smartdeskai.cliente;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Email;

public record ClienteRequest(

    @NotBlank(message = "O nome e obrigatorio")
    String nome,

    @NotBlank(message = "O email e obrigatorio")
    @Email(message = "O email e invalido")
    String email,

    @NotBlank(message = "O telefone e obrigatorio")
    String telefone
){}
