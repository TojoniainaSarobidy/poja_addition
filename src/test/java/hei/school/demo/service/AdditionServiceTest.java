package hei.school.demo.service;

import hei.school.demo.exception.BadRequestException;
import hei.school.demo.validator.AdditionValidator;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.*;

class AdditionServiceTest {
    private final AdditionValidator additionValidator = Mockito.mock(AdditionValidator.class);
    private final AdditionService additionService = new AdditionService(additionValidator);

    @Test
    void addition_ok() {
        assertEquals(3, additionService.addition(2, 1));
    }

    @Test
    void addition_ko_1() {
        Mockito.doThrow(BadRequestException.class).when(additionValidator).validator(null, 2);
        assertThrows(BadRequestException.class, () -> additionService.addition(null, 2));
    }

    @Test
    void addition_ko_2() {
        Mockito.doThrow(BadRequestException.class).when(additionValidator).validator(-2, 3);
        assertThrows(BadRequestException.class, () -> additionService.addition(-2, 3));
    }
}