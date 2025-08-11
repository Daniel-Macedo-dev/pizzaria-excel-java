package com.daniel.pizzaria.exceptions;

public class ErroProcessamentoException extends RuntimeException {

    public ErroProcessamentoException(String mensagem) {
        super(mensagem);
    }

    public ErroProcessamentoException(String mensagem, Throwable causa) {
        super(mensagem, causa);
    }
}
