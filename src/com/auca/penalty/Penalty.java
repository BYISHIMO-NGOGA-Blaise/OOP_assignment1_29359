package com.auca.penalty;
import com.auca.interfaces.*; import com.auca.taxobligation.TaxObligation; import com.auca.exceptions.ValidationException;
import java.math.BigDecimal;
public class Penalty implements Identifiable,Validatable {
 private String penaltyId,penaltyType; private TaxObligation obligation; private BigDecimal baseAmount,penaltyRate,penaltyAmount;
 public Penalty(String id,TaxObligation o,String t,BigDecimal b,BigDecimal r,BigDecimal a){penaltyId=id;obligation=o;penaltyType=t;baseAmount=b;penaltyRate=r;penaltyAmount=a;}
 public String getPenaltyId(){return penaltyId;} public TaxObligation getObligation(){return obligation;} public String getPenaltyType(){return penaltyType;} public BigDecimal getBaseAmount(){return baseAmount;} public BigDecimal getPenaltyRate(){return penaltyRate;} public BigDecimal getPenaltyAmount(){return penaltyAmount;}
 public String getId(){return penaltyId;} public String getDisplayName(){return penaltyType;} public boolean isActive(){return true;}
 public void validate()throws ValidationException{if(penaltyId==null||obligation==null||penaltyType==null||baseAmount==null||penaltyRate==null||penaltyAmount==null)throw new ValidationException("Penalty fields are required.");if(penaltyAmount.signum()<0)throw new ValidationException("Penalty amount cannot be negative.");}
 public void printDetails(){System.out.println(getSummary());} public String getSummary(){return penaltyId+" "+penaltyType+" "+penaltyAmount;}
}
