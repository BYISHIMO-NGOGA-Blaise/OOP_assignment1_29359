package com.auca.abstracts;

import com.auca.interfaces.*;
import com.auca.exceptions.ValidationException;
import java.time.LocalDate;

public abstract class TaxParty implements Identifiable, Validatable {
    private String partyId;
    private String firstName;
    private String lastName;
    private String email;
    private String phoneNumber;
    private LocalDate dateOfBirth;

    protected TaxParty(String partyId, String firstName, String lastName, String email, String phoneNumber, LocalDate dateOfBirth) {
        this.partyId = partyId; this.firstName = firstName; this.lastName = lastName;
        this.email = email; this.phoneNumber = phoneNumber; this.dateOfBirth = dateOfBirth;
    }
    public String getPartyId() { return partyId; }
    public void setPartyId(String partyId) { this.partyId = partyId; }
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
    public LocalDate getDateOfBirth() { return dateOfBirth; }
    public void setDateOfBirth(LocalDate dateOfBirth) { this.dateOfBirth = dateOfBirth; }
    public String getId() { return partyId; }
    public String getDisplayName() { return firstName + " " + lastName; }
    public void validate() throws ValidationException {
        if (partyId == null || partyId.trim().length() < 4 || partyId.trim().length() > 30)
            throw new ValidationException("Party ID must be 4-30 characters.");
        if (firstName == null || firstName.trim().length() < 2 || firstName.trim().length() > 60)
            throw new ValidationException("First name must be 2-60 characters.");
        if (lastName == null || lastName.trim().length() < 2 || lastName.trim().length() > 60)
            throw new ValidationException("Last name must be 2-60 characters.");
        if (email == null || email.length() > 120 || !email.matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$"))
            throw new ValidationException("Invalid email.");
        if (phoneNumber == null || !phoneNumber.matches("\\+?[0-9]{10,15}"))
            throw new ValidationException("Phone must contain 10-15 digits with optional leading +.");
        if (dateOfBirth == null) throw new ValidationException("Date of birth is required.");
    }
}
