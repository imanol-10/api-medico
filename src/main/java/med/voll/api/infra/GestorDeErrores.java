package med.voll.api.infra;

import org.hibernate.query.sqm.EntityTypeException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GestorDeErrores {

    @ExceptionHandler(EntityTypeException.class)
    public ResponseEntity gestionarError404(){
        return ResponseEntity.notFound().build();


    }
}
