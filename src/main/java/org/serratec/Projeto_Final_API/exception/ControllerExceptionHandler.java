package org.serratec.Projeto_Final_API.exception;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@ControllerAdvice
public class ControllerExceptionHandler extends ResponseEntityExceptionHandler {

    @Override
    protected ResponseEntity<Object> handleMethodArgumentNotValid(MethodArgumentNotValidException ex,
                                                                  HttpHeaders headers,
                                                                  HttpStatusCode status,
                                                                  WebRequest request) {

        List<String> erros = new ArrayList<>();
        for(FieldError er: ex.getBindingResult().getFieldErrors()) {
            erros.add(er.getField() + ": " +  er.getDefaultMessage());
        }

        ErrorResposta errorResposta = new ErrorResposta(
                status.value(),
                "Existem campos inválidos, confira o preenchimento",
                LocalDateTime.now(),
                erros
        );

        return ResponseEntity.status(status).body(errorResposta);
    }

    @Override
    protected ResponseEntity<Object> handleHttpMessageNotReadable(HttpMessageNotReadableException ex,
                                                                  HttpHeaders headers,
                                                                  HttpStatusCode status,
                                                                  WebRequest request) {
        ErrorResposta erro = new ErrorResposta(
                status.value(),
                "JSON inválido ou mal formatado",
                LocalDateTime.now(),
                List.of(ex.getMostSpecificCause().getMessage())
        );

        return ResponseEntity.badRequest().body(erro);
    }

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ErrorResposta> handleRuntimeException(RuntimeException ex) {
        ErrorResposta erro = new ErrorResposta(
                400,
                ex.getMessage(),
                LocalDateTime.now(),
                List.of(ex.getMessage())
        );
        return ResponseEntity.badRequest().body(erro);
    }
}
