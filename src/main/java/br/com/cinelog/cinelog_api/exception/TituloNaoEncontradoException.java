package br.com.cinelog.cinelog_api.exception;

public class TituloNaoEncontradoException extends RuntimeException {
    public TituloNaoEncontradoException(Long id) { super("Título com id " + id + " não encontrado");
    }
}
