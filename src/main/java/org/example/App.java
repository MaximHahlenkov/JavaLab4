package org.example;

import org.example.model.Person;
import org.example.parser.CsvPersonParser;

import java.util.List;

/**
 * Главный класс приложения.
 */
public class App {
    public static void main(String[] args) {
        String csvFilePath = "foreign_names.csv";

        CsvPersonParser parser = new CsvPersonParser();

        try {
            System.out.println("Начинаем чтение файла...");

            List<Person> persons = parser.parse(csvFilePath);

            System.out.println("Успешно прочитано записей: " + persons.size());
            System.out.println("--- Первые 5 записей для проверки ---");

            for (int i = 0; i < Math.min(5, persons.size()); i++) {
                System.out.println(persons.get(i));
            }

        } catch (Exception e) {
            System.err.println("Произошла ошибка при чтении файла: " + e.getMessage());
            e.printStackTrace();
        }
    }
}