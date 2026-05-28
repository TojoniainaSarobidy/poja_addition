package hei.school.demo.service;

import hei.school.demo.validator.AdditionValidator;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class AdditionService {
    private final AdditionValidator additionValidator;

    public int addition(Integer a, Integer b) {
        additionValidator.validator(a, b);
        return a + b;
    }
}
