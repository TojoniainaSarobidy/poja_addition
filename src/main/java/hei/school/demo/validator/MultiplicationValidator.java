package hei.school.demo.validator;

import hei.school.demo.exception.BadRequestException;
import org.springframework.stereotype.Component;

@Component
public class MultiplicationValidator {
    public void validate(Integer a, Integer b) {
        if (a == null || b == null) {
            throw new BadRequestException("Parameters 'a' and 'b' must not be null.");
        }
    }
}
