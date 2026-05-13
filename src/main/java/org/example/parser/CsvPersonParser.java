package org.example.parser;

import com.opencsv.CSVParserBuilder;
import com.opencsv.CSVReader;
import com.opencsv.CSVReaderBuilder;
import com.opencsv.exceptions.CsvValidationException;
import org.example.model.Division;
import org.example.model.Person;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Класс для чтения CSV-файла и преобразования строк в объекты Person.
 */
public class CsvPersonParser {
    private static final char SEPARATOR = ';';
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd.MM.yyyy");

    /**
     * Читает CSV файл и возвращает список людей.
     *
     * @param csvFilePath путь к файлу в ресурсах
     * @return список объектов Person
     */
    public List<Person> parse(String csvFilePath) throws IOException, CsvValidationException {
        List<Person> persons = new ArrayList<>();
        Map<String, Division> divisionCache = new HashMap<>();
        int divisionIdCounter = 1;

        try (InputStream in = getClass().getClassLoader().getResourceAsStream(csvFilePath)) {
            if (in == null) {
                throw new FileNotFoundException("Файл не найден в ресурсах: " + csvFilePath);
            }

            com.opencsv.CSVParser parser = new CSVParserBuilder().withSeparator(SEPARATOR).build();

            try (CSVReader reader = new CSVReaderBuilder(new InputStreamReader(in))
                    .withCSVParser(parser)
                    .withSkipLines(1)
                    .build()) {

                String[] nextLine;
                while ((nextLine = reader.readNext()) != null) {
                    if (nextLine.length < 6) {
                        continue; // Защита от пустых или битых строк
                    }

                    int id = Integer.parseInt(nextLine[0]);
                    String name = nextLine[1];
                    String gender = nextLine[2];
                    LocalDate birthDate = LocalDate.parse(nextLine[3], DATE_FORMATTER);
                    String divisionName = nextLine[4];
                    double salary = Double.parseDouble(nextLine[5]);

                    // Логика уникальных ID для подразделений
                    Division division = divisionCache.get(divisionName);
                    if (division == null) {
                        division = new Division(divisionIdCounter++, divisionName);
                        divisionCache.put(divisionName, division);
                    }

                    Person person = new Person(id, name, gender, division, salary, birthDate);
                    persons.add(person);
                }
            }
        }
        return persons;
    }
}