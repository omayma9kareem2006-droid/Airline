/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author SATELITE
 */
import java.time.LocalDate;

public abstract class Person {
    private String personId;
    private String name;
    private String passportNumber;
    private LocalDate dateOfBirth;

    public Person(String personId, String name, String passportNumber, LocalDate dateOfBirth) {

        if (personId == null || personId.isBlank())
            throw new IllegalArgumentException("Person id is required");
        if (!personId.matches("P\\d{4}"))
            throw new IllegalArgumentException("Person ID must start with P followed by 4 digits");
        if (name == null || name.isBlank())
            throw new IllegalArgumentException("Name is required");
        if (!name.matches("[a-zA-Z ]+"))
            throw new IllegalArgumentException("Name must contain letters only");
        if (passportNumber == null || passportNumber.isBlank())
            throw new IllegalArgumentException("Passport number is required");
        if (dateOfBirth == null || dateOfBirth.isAfter(LocalDate.now()))
            throw new IllegalArgumentException("Date of birth must be a past date");

        this.personId = personId;
        this.name = name;
        this.passportNumber = passportNumber;
        this.dateOfBirth = dateOfBirth;
    }

    public abstract String getRole();

    public abstract double getDiscountRate();

    public String getName() {
        return name;
    }

    public String getPersonId() {
        return personId;
    }

    public String getPassportNumber() {
        return passportNumber;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public void setName(String name) {
        if (name == null || name.isBlank())
            throw new IllegalArgumentException("Name is required");
        this.name = name;
    }

    public String toString() {
        return getRole() + " [id=" + personId + ", name=" + name + ", passport=" + passportNumber + "]";
    }

}
