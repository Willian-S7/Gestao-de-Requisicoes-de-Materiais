package com.wil.RequisicoesMateriais.exceptions;

import org.springframework.http.HttpStatus;

public class BusinessExceptions extends RuntimeException {
    
    private final HttpStatus erroStatus;

    public BusinessExceptions(HttpStatus erro, String message) {
        this.erroStatus = erro;
        super(message);
    }

    public HttpStatus getErroStatus() {
        return erroStatus;
    }
}
