package com.auca.individualtaxpayer;

import com.auca.abstracts.RegisteredTaxpayer;
import com.auca.exceptions.ValidationException;
import java.math.BigDecimal;
import java.time.LocalDate;

public class IndividualTaxpayer extends RegisteredTaxpayer {
    private String nationalId;
    private String occupation;
    private String businessName;
    private LocalDate businessStartDate;
    private BigDecimal annualTurnover;
    private boolean resident;

    public IndividualTaxpayer(String partyId, String firstName, String lastName, String email, String phoneNumber, LocalDate dateOfBirth,
                              String tin, LocalDate registrationDate, String status, String district, String sector, String office,
                              String nationalId, String occupation, String businessName, LocalDate businessStartDate, BigDecimal annualTurnover, boolean resident) {
        super(partyId, firstName, lastName, email, phoneNumber, dateOfBirth, tin, registrationDate, status, district, sector, office);
        this.nationalId=nationalId; this.occupation=occupation; this.businessName=businessName;
        this.businessStartDate=businessStartDate; this.annualTurnover=annualTurnover; this.resident=resident;
    }
    public String getNationalId(){return nationalId;} public void setNationalId(String v){nationalId=v;}
    public String getOccupation(){return occupation;} public void setOccupation(String v){occupation=v;}
    public String getBusinessName(){return businessName;} public void setBusinessName(String v){businessName=v;}
    public LocalDate getBusinessStartDate(){return businessStartDate;} public void setBusinessStartDate(LocalDate v){businessStartDate=v;}
    public BigDecimal getAnnualTurnover(){return annualTurnover;} public void setAnnualTurnover(BigDecimal v){annualTurnover=v;}
    public boolean isResident(){return resident;} public void setResident(boolean v){resident=v;}
    public void validate() throws ValidationException {
        super.validate();
        if(nationalId==null || !nationalId.matches("[0-9]{16}")) throw new ValidationException("National ID must be exactly 16 digits.");
        if(occupation==null || occupation.trim().isEmpty()) throw new ValidationException("Occupation is required.");
        if(annualTurnover==null || annualTurnover.signum()<0) throw new ValidationException("Annual turnover cannot be negative.");
    }
    public void printDetails(){System.out.println(getSummary());}
    public String getSummary(){return "Individual " + getDisplayName() + " (TIN " + getTin() + ", National ID " + nationalId + ")";}
}
