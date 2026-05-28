package hei.school.demo.service;

import hei.school.demo.exception.BadRequestException;
import hei.school.demo.validator.DivisionValidator;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.*;

class DivisionServiceTest {
    DivisionValidator divisionValidator = Mockito.mock(DivisionValidator.class);
    DivisionService divisionService = new DivisionService(divisionValidator);

    @Test
    void validated_ok() {
        assertEquals(2, divisionService.division(4, 2));
    }

    @Test
    void validated_ko_1() {
        Mockito.doThrow(BadRequestException.class).when(divisionValidator).validate(null, 3);
        assertThrows(BadRequestException.class, () -> divisionService.division(null, 3));
    }

    @Test
    void validated_ko_2() {
        Mockito.doThrow(BadRequestException.class).when(divisionValidator).validate(4, 0);
        assertThrows(BadRequestException.class, () -> divisionService.division(4, 0));
    }
}