package org.example.parser;

import com.opencsv.exceptions.CsvValidationException;
import org.example.model.Person;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit-тесты для проверки работы парсера.
 */
class CsvPersonParserTest {

    @Test
    void testParseValidCsv() throws IOException, CsvValidationException {
        CsvPersonParser parser = new CsvPersonParser();

        List<Person> persons = parser.parse("foreign_names.csv");

        assertNotNull(persons, "Список людей не должен быть null");
        assertFalse(persons.isEmpty(), "Список людей не должен быть пустым");

        Person firstPerson = persons.get(0);

        assertEquals(28281, firstPerson.getId(), "ID первого человека должен совпадать");
        assertEquals("Aahan", firstPerson.getName(), "Имя должно совпадать");
        assertEquals("Male", firstPerson.getGender(), "Пол должен совпадать");
        assertEquals("I", firstPerson.getDivision().getName(), "Название подразделения должно совпадать");
        assertEquals(4800.0, firstPerson.getSalary(), "Зарплата должна совпадать");
    }
}