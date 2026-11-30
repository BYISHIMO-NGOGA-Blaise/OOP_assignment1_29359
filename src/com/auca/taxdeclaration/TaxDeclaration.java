package com.auca.taxdeclaration;
import com.auca.interfaces.*; import com.auca.taxobligation.TaxObligation; import com.auca.exceptions.ValidationException;
import java.math.BigDecimal; import java.time.LocalDate;
public class TaxDeclaration implements Identifiable,Validatable {
 private String declarationId; private TaxObligation obligation; private LocalDate filingDate; private BigDecimal taxableAmount,declaredTax; private String status;
 public TaxDeclaration(String id,TaxObligation o,LocalDate f,BigDecimal ta,BigDecimal dt,String s){declarationId=id;obligation=o;filingDate=f;taxableAmount=ta;declaredTax=dt;status=s;}
 public String getDeclarationId(){return declarationId;} public TaxObligation getObligation(){return obligation;} public LocalDate getFilingDate(){return filingDate;} public BigDecimal getTaxableAmount(){return taxableAmount;} public BigDecimal getDeclaredTax(){return declaredTax;} public String getStatus(){return status;} public void setStatus(String s){status=s;}
 public String getId(){return declarationId;} public String getDisplayName(){return declarationId;} public boolean isActive(){return !"REJECTED".equals(status)&&!"ASSESSSED".equals(status);}
 public void validate()throws ValidationException{if(declarationId==null||obligation==null||filingDate==null||taxableAmount==null||declaredTax==null)throw new ValidationException("Declaration fields are required.");if(taxableAmount.signum()<0||declaredTax.signum()<0)throw new ValidationException("Tax amounts cannot be negative.");if(!"DRAFT".equals(status)&&!"FILED".equals(status)&&!"REJECTED".equals(status)&&!"ASSESSED".equals(status))throw new ValidationException("Invalid declaration status.");}
 public void printDetails(){System.out.println(getSummary());} public String getSummary(){return declarationId+" "+status+" taxable "+taxableAmount+" declared "+declaredTax;}
}
