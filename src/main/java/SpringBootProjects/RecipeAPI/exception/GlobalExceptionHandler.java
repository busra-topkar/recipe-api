package SpringBootProjects.RecipeAPI.exception;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(RecipeNotFoundException.class)
    public String recipeNotFoundException(RecipeNotFoundException exception) {
        return exception.getMessage();
    }
}