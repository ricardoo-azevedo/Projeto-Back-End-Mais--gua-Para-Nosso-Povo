package br.ricardoo_azevedo.api_agua_para_todos_spring.exceptionHandler.formatter;

import org.springframework.http.HttpStatus;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter @Setter @ToString @NoArgsConstructor @AllArgsConstructor
public class RestErrorMensagem {

    private HttpStatus status;

    private String mensagem;
}