package learningSpringbootApp.exception.handling.responseStatus;


import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value = HttpStatus.FORBIDDEN, reason = "This is basically a message which we can pass")
public class CustomExceptionNew extends RuntimeException {

    HttpStatus status;

    public CustomExceptionNew(HttpStatus status, String message) {
        super(message);
        this.status = status;
    }
}
