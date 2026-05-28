package hei.school.demo.service;

import hei.school.demo.exception.BadRequestException;
import hei.school.demo.validator.SubtractionValidator;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.*;

class SubtractionServiceTest {
    SubtractionValidator subtractionValidator = Mockito.mock(SubtractionValidator.class);
    SubtractionService subtractionService = new SubtractionService(subtractionValidator);

    @Test
    void subtraction_ok() {
        assertEquals(4, subtractionService.subtraction(9, 5));
    }

    @Test
    void subtraction_ko() {
        Mockito.doThrow(BadRequestException.class).when(subtractionValidator).validate(null, -2);
        assertThrows(BadRequestException.class, () -> subtractionService.subtraction(null, -2));
    }
}