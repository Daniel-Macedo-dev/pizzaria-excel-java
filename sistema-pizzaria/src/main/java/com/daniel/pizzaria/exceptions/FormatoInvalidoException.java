package com.daniel.pizzaria.exceptions;

public class FormatoInvalidoException extends RuntimeException {

    public FormatoInvalidoException(String mensagem) {
        super(mensagem);
    }

    public FormatoInvalidoException(String mensagem, Throwable causa) {
        super(mensagem, causa);
    }
}
