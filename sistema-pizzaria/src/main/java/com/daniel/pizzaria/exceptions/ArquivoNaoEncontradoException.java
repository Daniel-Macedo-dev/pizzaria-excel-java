package com.daniel.pizzaria.exceptions;

public class ArquivoNaoEncontradoException extends RuntimeException {
    public ArquivoNaoEncontradoException(String mensagem){
        super(mensagem);
    }

    public ArquivoNaoEncontradoException(String mensagem, Throwable causa){
        super(mensagem, causa);
    }
}
