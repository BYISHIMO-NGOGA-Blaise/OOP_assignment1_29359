package com.auca.taxclearance;
import com.auca.interfaces.*; import com.auca.abstracts.RegisteredTaxpayer; import com.auca.revenueofficer.RevenueOfficer; import com.auca.exceptions.ValidationException;
import java.time.LocalDate;
public class TaxClearance implements Identifiable,Validatable {
 private String clearanceId,status; private RegisteredTaxpayer taxpayer; private LocalDate requestDate,expiryDate; private RevenueOfficer approvedBy;
 public TaxClearance(String id,RegisteredTaxpayer t,LocalDate request,LocalDate expiry,String s,RevenueOfficer o){clearanceId=id;taxpayer=t;requestDate=request;expiryDate=expiry;status=s;approvedBy=o;}
 public String getClearanceId(){return clearanceId;} public RegisteredTaxpayer getTaxpayer(){return taxpayer;} public LocalDate getRequestDate(){return requestDate;} public LocalDate getExpiryDate(){return expiryDate;} public String getStatus(){return status;} public RevenueOfficer getApprovedBy(){return approvedBy;}
 public String getId(){return clearanceId;} public String getDisplayName(){return clearanceId;} public boolean isActive(){return "APPROVED".equals(status)&&expiryDate.isAfter(LocalDate.now());}
 public void validate()throws ValidationException{if(clearanceId==null||taxpayer==null||requestDate==null||expiryDate==null||approvedBy==null)throw new ValidationException("Clearance fields are required.");if(!expiryDate.isAfter(requestDate))throw new ValidationException("Expiry must be after request date.");if(!"PENDING".equals(status)&&!"APPROVED".equals(status)&&!"REJECTED".equals(status)&&!"CANCELLED".equals(status))throw new ValidationException("Invalid clearance status.");}
 public void printDetails(){System.out.println(getSummary());} public String getSummary(){return clearanceId+" "+status+" expires "+expiryDate;}
}
