package com.auca.corporatetaxpayer;
import com.auca.abstracts.RegisteredTaxpayer;
import com.auca.exceptions.ValidationException;
import java.math.BigDecimal; import java.time.LocalDate;
public class CorporateTaxpayer extends RegisteredTaxpayer {
    private String companyRegistrationNo; private String legalName; private LocalDate incorporationDate;
    private String businessSector; private String authorizedRepresentative; private BigDecimal annualTurnover;
    public CorporateTaxpayer(String p,String f,String l,String e,String ph,LocalDate dob,String tin,LocalDate reg,String st,String d,String s,String o,
                             String c,String ln,LocalDate inc,String bs,String ar,BigDecimal turnover){
        super(p,f,l,e,ph,dob,tin,reg,st,d,s,o); companyRegistrationNo=c; legalName=ln; incorporationDate=inc; businessSector=bs; authorizedRepresentative=ar; annualTurnover=turnover;}
    public String getCompanyRegistrationNo(){return companyRegistrationNo;} public void setCompanyRegistrationNo(String v){companyRegistrationNo=v;}
    public String getLegalName(){return legalName;} public void setLegalName(String v){legalName=v;}
    public LocalDate getIncorporationDate(){return incorporationDate;} public void setIncorporationDate(LocalDate v){incorporationDate=v;}
    public String getBusinessSector(){return businessSector;} public void setBusinessSector(String v){businessSector=v;}
    public String getAuthorizedRepresentative(){return authorizedRepresentative;} public void setAuthorizedRepresentative(String v){authorizedRepresentative=v;}
    public BigDecimal getAnnualTurnover(){return annualTurnover;} public void setAnnualTurnover(BigDecimal v){annualTurnover=v;}
    public void validate() throws ValidationException {
        super.validate();
        if(companyRegistrationNo==null || !companyRegistrationNo.matches("[A-Z0-9-]{5,30}")) throw new ValidationException("Company registration number must be 5-30 uppercase letters/digits/hyphens.");
        if(legalName==null || legalName.trim().length()<3 || legalName.trim().length()>120) throw new ValidationException("Legal name must be 3-120 characters.");
        if(incorporationDate==null || annualTurnover==null || annualTurnover.signum()<0) throw new ValidationException("Valid incorporation date and non-negative turnover are required.");
    }
    public void printDetails(){System.out.println(getSummary());}
    public String getSummary(){return "Corporate " + legalName + " (TIN " + getTin() + ", Reg " + companyRegistrationNo + ")";}
}
