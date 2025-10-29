package org.serratec.Projeto_Final_API.exception;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.multipart.MaxUploadSizeExceededException;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@ControllerAdvice
public class ControllerExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResposta> handleMethodArgumentNotValid(MethodArgumentNotValidException ex) {
        List<String> erros = ex.getBindingResult().getFieldErrors().stream()
                .map(er -> er.getField() + ": " + er.getDefaultMessage())
                .collect(Collectors.toList());

        ErrorResposta errorResposta = new ErrorResposta(
                HttpStatus.BAD_REQUEST.value(),
                "Existem campos inválidos, confira o preenchimento",
                LocalDateTime.now(),
                erros
        );

        return new ResponseEntity<>(errorResposta, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErrorResposta> handleHttpMessageNotReadable(HttpMessageNotReadableException ex) {

        ex.getMostSpecificCause();
        ErrorResposta erro = new ErrorResposta(
                HttpStatus.BAD_REQUEST.value(),
                "JSON inválido ou corpo da requisição vazio",
                LocalDateTime.now(),
                List.of(ex.getMostSpecificCause().getMessage())
        );

        return new ResponseEntity<>(erro, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<Map<String, String>> handleEntityNotFound(EntityNotFoundException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(Map.of("erro", ex.getMessage()));
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, String>> handleIllegalArgument(IllegalArgumentException ex) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(Map.of("erro", ex.getMessage()));
    }

    @ExceptionHandler(MaxUploadSizeExceededException.class)
    public ResponseEntity<Map<String, String>> handleMaxSizeException(MaxUploadSizeExceededException ex) {
        return ResponseEntity.status(HttpStatus.PAYLOAD_TOO_LARGE)
                .body(Map.of("erro", "O arquivo enviado é muito grande."));
    }

    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<ErrorResposta> handleNotFoundException(NotFoundException ex) {
        ErrorResposta erro = new ErrorResposta(
                HttpStatus.NOT_FOUND.value(),
                "Recurso não encontrado",
                LocalDateTime.now(),
                Collections.singletonList(ex.getMessage())
        );
        return new ResponseEntity<>(erro, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<org.serratec.Projeto_Final_API.exception.ErrorResposta> handleBadRequestException(BadRequestException ex) {
        ErrorResposta erro = new ErrorResposta(
                HttpStatus.BAD_REQUEST.value(),
                "Operação não permitida",
                LocalDateTime.now(),
                List.of(ex.getMessage())
        );
        return new ResponseEntity<>(erro, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ErrorResposta> handleDataIntegrityViolation(DataIntegrityViolationException ex) {

        ErrorResposta erro = new ErrorResposta(
                HttpStatus.BAD_REQUEST.value(),
                "Operação não permitida",
                LocalDateTime.now(),
                Collections.singletonList("Não é possível deletar este recurso pois ele está vinculado a outros registros (ex: pedidos, avaliações).")
        );

        return new ResponseEntity<>(erro, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResposta> handleGeneric(Exception ex) {
        ErrorResposta erro = new ErrorResposta(
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                "Erro interno no servidor",
                LocalDateTime.now(),
                Collections.singletonList("Ocorreu um erro inesperado. Contate o suporte.")
        );
        return new ResponseEntity<>(erro, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
