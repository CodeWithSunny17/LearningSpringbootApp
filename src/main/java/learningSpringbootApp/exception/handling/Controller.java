package learningSpringbootApp.exception.handling;

import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.util.Date;

@RequestMapping(value = "/api/")
@RestController
public class Controller {


    @GetMapping(path = "/get-users")
    public ResponseEntity<?> getUsers() {

        throw new CustomException(HttpStatus.BAD_REQUEST, "UserID is missing");
    }

    @GetMapping(path = "/get-user-history")
    public ResponseEntity<?> getUserHistory() {

        throw new IllegalArgumentException("Inappropriate arg passed");
    }


    /**
     * Controller level exception handling
     */
    @ExceptionHandler(CustomException.class)
    public ResponseEntity<Object> handleCustomException(CustomException ex) {

        ErrorResponse body = new ErrorResponse(new Date(), ex.getMessage(), ex.getStatus().value());

        return new ResponseEntity<Object>(body, ex.getStatus()); //response body, http status
    }


    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Object> handleIllegalArgException(IllegalArgumentException ex) {

        return new ResponseEntity<Object>(ex.getMessage(), HttpStatus.BAD_REQUEST); //response body, http status
    }

//    // We can handle multiple exception in one handler like this
//    @ExceptionHandler(CustomException.class ,IllegalArgumentException.class)
//    public ResponseEntity<Object> handleMultipleExceptions(Exception ex) {
//
//        return new ResponseEntity<Object>(ex.getMessage(), HttpStatus.BAD_REQUEST); //response body, http status
//    }


    // without returning Response entity, in thid case default attributes will come into the picture
    @ExceptionHandler(IllegalArgumentException.class)
    public void handleWithoutResEntityException(HttpServletResponse response, Exception ex) throws IOException {

        response.sendError(HttpStatus.BAD_REQUEST.value(), ex.getMessage());
    }
    
}
