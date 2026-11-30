package com.auca.taxassessment;
import com.auca.interfaces.*; import com.auca.taxdeclaration.TaxDeclaration; import com.auca.exceptions.ValidationException;
import java.math.BigDecimal; import java.time.LocalDate;
public class TaxAssessment implements Identifiable,Validatable {
 private String assessmentId; private TaxDeclaration declaration; private BigDecimal assessedTax,adjustmentAmount; private LocalDate assessmentDate; private String status;
 public TaxAssessment(String id,TaxDeclaration d,BigDecimal at,BigDecimal aa,LocalDate date,String s){assessmentId=id;declaration=d;assessedTax=at;adjustmentAmount=aa;assessmentDate=date;status=s;}
 public String getAssessmentId(){return assessmentId;} public TaxDeclaration getDeclaration(){return declaration;} public BigDecimal getAssessedTax(){return assessedTax;} public BigDecimal getAdjustmentAmount(){return adjustmentAmount;} public LocalDate getAssessmentDate(){return assessmentDate;} public String getStatus(){return status;} public void setStatus(String s){status=s;}
 public BigDecimal getTotal(){return assessedTax.add(adjustmentAmount);}
 public String getId(){return assessmentId;} public String getDisplayName(){return assessmentId;} public boolean isActive(){return "CONFIRMED".equals(status)||"DRAFT".equals(status);}
 public void validate()throws ValidationException{if(assessmentId==null||declaration==null||assessedTax==null||adjustmentAmount==null||assessmentDate==null)throw new ValidationException("Assessment fields are required.");if(getTotal().signum()<0)throw new ValidationException("Assessment total cannot be negative.");if(!"DRAFT".equals(status)&&!"CONFIRMED".equals(status)&&!"CANCELLED".equals(status))throw new ValidationException("Invalid assessment status.");}
 public void printDetails(){System.out.println(getSummary());} public String getSummary(){return assessmentId+" "+status+" total "+getTotal();}
}
