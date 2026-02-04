package ru.netology.HW5.HW5mvn.services;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;


public class CountVacationServiceTest {


    @ParameterizedTest
    @CsvFileSource(files = "src/test/resources/CountVacation.csv")
    public void testCountVacation(int expected, int income, int expenses, int threshold) {
        CountVacationService service = new CountVacationService();
        int actual = service.calculate(income, expenses, threshold);
        Assertions.assertEquals(expected, actual);
    }
}

