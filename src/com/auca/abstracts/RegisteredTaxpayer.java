package com.auca.abstracts;

import com.auca.exceptions.ValidationException;
import java.time.LocalDate;

public abstract class RegisteredTaxpayer extends TaxParty {
    private String tin;
    private LocalDate registrationDate;
    private String taxpayerStatus;
    private String district;
    private String sector;
    private String taxOffice;

    protected RegisteredTaxpayer(String partyId, String firstName, String lastName, String email, String phoneNumber, LocalDate dateOfBirth,
                                 String tin, LocalDate registrationDate, String taxpayerStatus, String district, String sector, String taxOffice) {
        super(partyId, firstName, lastName, email, phoneNumber, dateOfBirth);
        this.tin = tin; this.registrationDate = registrationDate; this.taxpayerStatus = taxpayerStatus;
        this.district = district; this.sector = sector; this.taxOffice = taxOffice;
    }
    public String getTin() { return tin; }
    public void setTin(String tin) { this.tin = tin; }
    public LocalDate getRegistrationDate() { return registrationDate; }
    public void setRegistrationDate(LocalDate registrationDate) { this.registrationDate = registrationDate; }
    public String getTaxpayerStatus() { return taxpayerStatus; }
    public void setTaxpayerStatus(String taxpayerStatus) { this.taxpayerStatus = taxpayerStatus; }
    public String getDistrict() { return district; }
    public void setDistrict(String district) { this.district = district; }
    public String getSector() { return sector; }
    public void setSector(String sector) { this.sector = sector; }
    public String getTaxOffice() { return taxOffice; }
    public void setTaxOffice(String taxOffice) { this.taxOffice = taxOffice; }
    public boolean isActive() { return "ACTIVE".equalsIgnoreCase(taxpayerStatus); }
    public void validate() throws ValidationException {
        super.validate();
        if (tin == null || !tin.matches("[0-9]{9}")) throw new ValidationException("TIN must be exactly 9 digits.");
        if (registrationDate == null) throw new ValidationException("Registration date is required.");
        if (!"ACTIVE".equals(taxpayerStatus) && !"INACTIVE".equals(taxpayerStatus))
            throw new ValidationException("Taxpayer status must be ACTIVE or INACTIVE.");
        if (district == null || district.trim().isEmpty() || sector == null || sector.trim().isEmpty() || taxOffice == null || taxOffice.trim().isEmpty())
            throw new ValidationException("District, sector and tax office are required.");
    }
}
