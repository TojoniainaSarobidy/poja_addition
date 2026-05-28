package hei.school.demo.service;

import hei.school.demo.validator.SubtractionValidator;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class SubtractionService {
    private final SubtractionValidator subtractionValidator;

    public int subtraction(Integer a, Integer b) {
        subtractionValidator.validate(a, b);
        return a - b;
    }
}
