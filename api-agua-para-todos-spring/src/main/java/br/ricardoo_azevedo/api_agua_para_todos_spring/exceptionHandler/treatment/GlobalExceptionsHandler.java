
package br.ricardoo_azevedo.api_agua_para_todos_spring.exceptionHandler.treatment;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import br.ricardoo_azevedo.api_agua_para_todos_spring.exceptionHandler.exceptions.MembroNaoEncontradoException;
import br.ricardoo_azevedo.api_agua_para_todos_spring.exceptionHandler.formatter.RestErrorMensagem;

public class GlobalExceptionsHandler extends ResponseEntityExceptionHandler {

    @ExceptionHandler(MembroNaoEncontradoException.class)
    ResponseEntity<RestErrorMensagem> MembroNaoEncontradoException(MembroNaoEncontradoException exception) {
        RestErrorMensagem response = new RestErrorMensagem(HttpStatus.NOT_FOUND, exception.getMessage()); 
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
    }
}