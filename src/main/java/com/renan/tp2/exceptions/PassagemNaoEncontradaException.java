package com.renan.tp2.exceptions;

import org.springframework.http.HttpStatus;

public class PassagemNaoEncontradaException extends CustomException{

    public PassagemNaoEncontradaException(){
        statusCode = HttpStatus.NOT_FOUND;
        message = "Passagem não encontrada.";
    }
}
