package com.auca.taxobligation;
import com.auca.interfaces.*; import com.auca.abstracts.RegisteredTaxpayer; import com.auca.taxtype.TaxType; import com.auca.exceptions.ValidationException;
import java.time.LocalDate;
public class TaxObligation implements Identifiable,Validatable {
 private String obligationId; private RegisteredTaxpayer taxpayer; private TaxType taxType; private LocalDate periodStart,periodEnd,dueDate;
 public TaxObligation(String id,RegisteredTaxpayer t,TaxType tt,LocalDate s,LocalDate e,LocalDate d){obligationId=id;taxpayer=t;taxType=tt;periodStart=s;periodEnd=e;dueDate=d;}
 public String getObligationId(){return obligationId;} public RegisteredTaxpayer getTaxpayer(){return taxpayer;} public TaxType getTaxType(){return taxType;} public LocalDate getPeriodStart(){return periodStart;} public LocalDate getPeriodEnd(){return periodEnd;} public LocalDate getDueDate(){return dueDate;}
 public String getId(){return obligationId;} public String getDisplayName(){return obligationId;} public boolean isActive(){return taxpayer.isActive()&&taxType.isActive();}
 public void validate()throws ValidationException{if(taxpayer==null||taxType==null)throw new ValidationException("Taxpayer and tax type are required.");if(periodStart==null||periodEnd==null||dueDate==null||periodStart.isAfter(periodEnd)||dueDate.isBefore(periodEnd))throw new ValidationException("Invalid tax period.");}
 public void printDetails(){System.out.println(getSummary());} public String getSummary(){return obligationId+" - "+taxpayer.getTin()+" - "+taxType.getTaxCode()+" "+periodStart+" to "+periodEnd;}
}
