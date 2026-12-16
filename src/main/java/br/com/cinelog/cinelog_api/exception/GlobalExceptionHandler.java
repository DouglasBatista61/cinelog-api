package br.com.cinelog.cinelog_api.exception;

import br.com.cinelog.cinelog_api.dto.ErroResposta;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.ErrorResponse;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.util.LinkedHashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {
    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErroResposta> tratarValidacao(MethodArgumentNotValidException ex) {
        Map<String, String> campos = new LinkedHashMap<>();
        for (FieldError erro : ex.getFieldErrors()) {
            campos.put(erro.getField(), erro.getDefaultMessage());
        }
        HttpStatus status = HttpStatus.BAD_REQUEST;
        ErroResposta resposta = new ErroResposta(status.value(), "Dados inválidos", campos);
        return ResponseEntity.status(status).body(resposta);
    }

    @ExceptionHandler(TituloNaoEncontradoException.class)
    public ResponseEntity<ErroResposta> tituloNaoEncontrado(TituloNaoEncontradoException ex) {
        HttpStatus status = HttpStatus.NOT_FOUND;
        ErroResposta resposta = new ErroResposta(status.value(), ex.getMessage(), Map.of());
        return ResponseEntity.status(status).body(resposta);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErroResposta> tratarJsonInvalido(HttpMessageNotReadableException ex) {
        HttpStatus status = HttpStatus.BAD_REQUEST;
        ErroResposta resposta = new ErroResposta(status.value(),
                "Corpo da requisição inválido, verifique a estrutura do JSON e dados digitados", Map.of());
        return ResponseEntity.status(status).body(resposta);
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ErroResposta> tratarTipoInvalido(MethodArgumentTypeMismatchException ex) {
        HttpStatus status = HttpStatus.BAD_REQUEST;
        String mensagem = "Valor '" + ex.getValue() + "' inválido para o parâmetro '" + ex.getName() + "'";
        ErroResposta resposta = new ErroResposta(status.value(), mensagem, Map.of());
        return ResponseEntity.status(status).body(resposta);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErroResposta> tratarErroInesperado(Exception ex) {
        HttpStatusCode status = HttpStatus.INTERNAL_SERVER_ERROR;
        String mensagem = "Erro interno no servidor. Tente novamente mais tarde.";

        if (ex instanceof ErrorResponse erroSpring) {
            status = erroSpring.getStatusCode();
            mensagem = erroSpring.getBody().getDetail();
        } else {
            log.error("Erro inesperado", ex);
        }

        ErroResposta resposta = new ErroResposta(status.value(), mensagem, Map.of());
        return ResponseEntity.status(status).body(resposta);
    }
}
