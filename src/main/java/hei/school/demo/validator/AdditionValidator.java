package hei.school.demo.validator;

import hei.school.demo.exception.BadRequestException;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor
public class AdditionValidator {
    public void validator(Integer a, Integer b) {
        if (b == null || a == null) {
            throw new BadRequestException("Parameters 'a' and 'b' must not be null.");
        }
        if (a < 0 || b < 0) {
            throw new BadRequestException("Both 'a' and 'b' must be non-negative values.");
        }
    }
}
