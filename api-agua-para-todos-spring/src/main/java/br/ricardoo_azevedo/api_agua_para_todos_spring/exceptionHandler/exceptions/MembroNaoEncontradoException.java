package br.ricardoo_azevedo.api_agua_para_todos_spring.exceptionHandler.exceptions;

public class MembroNaoEncontradoException extends RuntimeException {

   public MembroNaoEncontradoException () {
        super("Membro não encontrado!");
   }

   public  MembroNaoEncontradoException (String mensagem){
        super(mensagem);
   }
}
