package hei.school.demo.endpoint.rest.controller.health;

import hei.school.demo.exception.BadRequestException;
import hei.school.demo.service.AdditionService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
public class AdditionController {
    private final AdditionService additionService;

    @GetMapping(value = "/add")
    public ResponseEntity<?> addition(@RequestParam(value = "a", required = false) Integer a, @RequestParam(value = "b", required = false) Integer b) {
        try {
            int result = additionService.addition(a, b);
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
