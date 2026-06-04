package med.voll.api.execption;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.HandlerMethodValidationException;

@RestControllerAdvice
public class TratadorDeErros {

    private record ErroDeValidacao(
            String campo,
            String mensagem) {
        public ErroDeValidacao(FieldError fieldError) {
            this(
                    fieldError.getField(),
                    fieldError.getDefaultMessage());
        }
    }

    @ExceptionHandler(EntityNotFoundException.class)
    public ResponseEntity<?> tratarErro404() {
        return ResponseEntity.notFound().build();
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<?> tratarErro400(MethodArgumentNotValidException exception) {
        var erros = exception.getFieldErrors();
        return ResponseEntity.badRequest()
                .body(erros.stream().map(ErroDeValidacao::new).toList());
    }

    private record ErroDeIntegridade(String mensagem) {
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<?> tratarErroDeIntegridade() {
        return ResponseEntity.badRequest()
                .body(new ErroDeIntegridade("Erro de integridade nos dados"));
    }

    @ExceptionHandler(HandlerMethodValidationException.class)
    public ResponseEntity<?> tratarErroValidacao(
            HandlerMethodValidationException ex) {

        var erros = ex.getAllErrors()
                .stream()
                .map(erro -> erro.getDefaultMessage())
                .toList();

        return ResponseEntity.badRequest().body(erros);
    }
}
