package hei.school.demo.service;

import hei.school.demo.validator.MultiplicationValidator;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class MultiplicationService {
    private final MultiplicationValidator multiplicationValidator;

    public int multiplication(Integer a, Integer b) {
        multiplicationValidator.validate(a, b);
        return a * b;
    }
}
