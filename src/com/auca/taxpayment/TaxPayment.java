package com.auca.taxpayment;
import com.auca.interfaces.*; import com.auca.taxassessment.TaxAssessment; import com.auca.exceptions.ValidationException;
import java.math.BigDecimal; import java.time.LocalDate;
public class TaxPayment implements Identifiable,Validatable {
 private String paymentId,paymentReference,paymentMethod; private TaxAssessment assessment; private BigDecimal amount; private LocalDate paymentDate;
 public TaxPayment(String id,TaxAssessment a,String ref,BigDecimal amount,LocalDate date,String method){paymentId=id;assessment=a;paymentReference=ref;this.amount=amount;paymentDate=date;paymentMethod=method;}
 public String getPaymentId(){return paymentId;} public TaxAssessment getAssessment(){return assessment;} public String getPaymentReference(){return paymentReference;} public BigDecimal getAmount(){return amount;} public LocalDate getPaymentDate(){return paymentDate;} public String getPaymentMethod(){return paymentMethod;}
 public String getId(){return paymentId;} public String getDisplayName(){return paymentReference;} public boolean isActive(){return true;}
 public void validate()throws ValidationException{if(paymentId==null||assessment==null||paymentReference==null||amount==null||paymentDate==null||paymentMethod==null)throw new ValidationException("Payment fields are required.");if(amount.signum()<0)throw new ValidationException("Payment amount must be positive.");}
 public void printDetails(){System.out.println(getSummary());} public String getSummary(){return paymentId+" "+paymentReference+" "+amount+" "+paymentDate;}
}
