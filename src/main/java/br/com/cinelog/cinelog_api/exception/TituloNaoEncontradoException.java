package br.com.cinelog.cinelog_api.exception;

public class TituloNaoEncontradoException extends RuntimeException {
    public TituloNaoEncontradoException(Long id) {
        super( "Titulo com id " + id + " não encontrado");
    }
}
