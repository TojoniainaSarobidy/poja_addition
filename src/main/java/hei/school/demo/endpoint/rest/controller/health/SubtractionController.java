package hei.school.demo.endpoint.rest.controller.health;

import hei.school.demo.exception.BadRequestException;
import hei.school.demo.service.SubtractionService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
public class SubtractionController {
    private final SubtractionService subtractionService;

    @GetMapping(value = "/sub")
    public ResponseEntity<?> subtraction(@RequestParam(required = false, value = "a") Integer a, @RequestParam(required = false, value = "b") Integer b) {
        try {
            Integer result = subtractionService.subtraction(a, b);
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
