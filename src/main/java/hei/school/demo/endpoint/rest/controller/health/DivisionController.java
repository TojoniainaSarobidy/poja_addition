package hei.school.demo.endpoint.rest.controller.health;

import hei.school.demo.exception.BadRequestException;
import hei.school.demo.service.DivisionService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
public class DivisionController {
    private final DivisionService divisionService;

    @GetMapping(value = "/div")
    public ResponseEntity<?> division(@RequestParam(required = false, value = "a") Integer a, @RequestParam(required = false, value = "b") Integer b) {
        try {
            int result = divisionService.division(a, b);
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
