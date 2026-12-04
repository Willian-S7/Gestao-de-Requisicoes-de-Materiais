package com.wil.RequisicoesMateriais.exceptions;

import java.time.LocalDateTime;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.wil.RequisicoesMateriais.dto.response.ErroResponse;

@RestControllerAdvice 
public class GlobalExceptionHandler {

    @ExceptionHandler(BusinessExceptions.class)
    public ResponseEntity<ErroResponse> handleBusinessExceptions(BusinessExceptions erro) {

        ErroResponse erroResponse = new ErroResponse(
            erro.getErroStatus().value(),
            erro.getMessage(),
            LocalDateTime.now()
        );

        return ResponseEntity.status(erroResponse.status()).body(erroResponse);
    }

}
