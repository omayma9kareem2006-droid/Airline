/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.airlinereservationsystem;

/**
 *
 * @author SATELITE
 */
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


public class FlightAttendant extends Employee {

    private static final double BONUS_PER_LANGUAGE = 100.0;

    private final List<String> languages;

    public FlightAttendant(String personId, String name, String passportNumber, LocalDate dateOfBirth,
                           String employeeId, double baseSalary, List<String> languages) {
        super(personId, name, passportNumber, dateOfBirth, employeeId, baseSalary);
        if (languages == null || languages.isEmpty())
            throw new IllegalArgumentException("At least one language is required");
        this.languages = new ArrayList<>(languages);   // defensive copy
    }

    @Override
    public double calculateSalary() {
        return getBaseSalary() + languages.size() * BONUS_PER_LANGUAGE;
    }

    @Override
    public String getRole() {
        return "Flight Attendant";
    }

    public void addLanguage(String language) {
        if (language == null || language.isBlank())
            throw new IllegalArgumentException("Language cannot be empty");
        if (!languages.contains(language))
            languages.add(language);
    }

   
    public List<String> getLanguages() {
        return Collections.unmodifiableList(languages);
    }

    @Override
    public String toString() {
        return super.toString() + ", languages=" + languages;
    }
}
