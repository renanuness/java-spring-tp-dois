package com.renan.tp2.exceptions;

import org.springframework.http.HttpStatus;

public class AssentoOcupadoException extends CustomException{

    public AssentoOcupadoException(){
        statusCode = HttpStatus.BAD_REQUEST;
        message = "O assento escolhido já está ocupado, escolha outro.";
    }
}
