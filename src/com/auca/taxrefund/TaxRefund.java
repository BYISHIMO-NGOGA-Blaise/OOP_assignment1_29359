package com.auca.taxrefund;
import com.auca.interfaces.*; import com.auca.abstracts.RegisteredTaxpayer; import com.auca.taxassessment.TaxAssessment; import com.auca.exceptions.ValidationException;
import java.math.BigDecimal; import java.time.LocalDate;
public class TaxRefund implements Identifiable,Validatable {
 private String refundId,status; private RegisteredTaxpayer taxpayer; private TaxAssessment assessment; private BigDecimal requestedAmount; private LocalDate requestDate;
 public TaxRefund(String id,RegisteredTaxpayer t,TaxAssessment a,BigDecimal amount,LocalDate date,String s){refundId=id;taxpayer=t;assessment=a;requestedAmount=amount;requestDate=date;status=s;}
 public String getRefundId(){return refundId;} public RegisteredTaxpayer getTaxpayer(){return taxpayer;} public TaxAssessment getAssessment(){return assessment;} public BigDecimal getRequestedAmount(){return requestedAmount;} public LocalDate getRequestDate(){return requestDate;} public String getStatus(){return status;} public void setStatus(String s){status=s;}
 public String getId(){return refundId;} public String getDisplayName(){return refundId;} public boolean isActive(){return "PENDING".equals(status)||"APPROVED".equals(status);}
 public void validate()throws ValidationException{if(refundId==null||taxpayer==null||assessment==null||requestedAmount==null||requestDate==null||status==null)throw new ValidationException("Refund fields are required.");if(requestedAmount.signum()<0)throw new ValidationException("Refund amount cannot be negative.");}
 public void printDetails(){System.out.println(getSummary());} public String getSummary(){return refundId+" "+status+" "+requestedAmount;}
}
