package hei.school.demo.service;

import hei.school.demo.validator.DivisionValidator;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class DivisionService {
    private final DivisionValidator divisionValidator;

    public int division(Integer a, Integer b) {
        divisionValidator.validate(a, b);
        return a / b;
    }
}
