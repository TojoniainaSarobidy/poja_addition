package hei.school.demo.service;

import hei.school.demo.exception.BadRequestException;
import hei.school.demo.validator.MultiplicationValidator;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.*;

class MultiplicationServiceTest {
    MultiplicationValidator multiplicationValidator = Mockito.mock(MultiplicationValidator.class);
    MultiplicationService multiplicationService = new MultiplicationService(multiplicationValidator);

    @Test
    void multiplication_ok() {
        assertEquals(9, multiplicationService.multiplication(3, 3));
    }

    @Test
    void multiplication_ko() {
        Mockito.doThrow(BadRequestException.class).when(multiplicationValidator).validate(null, 5);
        assertThrows(BadRequestException.class, () -> multiplicationService.multiplication(null, 5));
    }
}