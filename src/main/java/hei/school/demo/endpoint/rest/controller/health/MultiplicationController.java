package hei.school.demo.endpoint.rest.controller.health;

import hei.school.demo.exception.BadRequestException;
import hei.school.demo.service.MultiplicationService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
public class MultiplicationController {
    private final MultiplicationService multiplicationService;

    @GetMapping(value = "/mul")
    public ResponseEntity<?> multiplication(@RequestParam(value = "a", required = false) Integer a, @RequestParam(value = "b", required = false) Integer b) {
        try {
            int result = multiplicationService.multiplication(a, b);
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .header("Content-Type", "application/json")
                    .body(result);
        } catch (BadRequestException e) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .header("Content-Type", "text/plain")
                    .body(e.getMessage());
        }
    }
}
