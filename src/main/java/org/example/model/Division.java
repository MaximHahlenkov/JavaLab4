package org.example.model;

/**
 * Класс, представляющий сущность Подразделение.
 */
public class Division {
    private int id;
    private String name;

    public Division(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "Division{id=" + id + ", name='" + name + "'}";
    }
}