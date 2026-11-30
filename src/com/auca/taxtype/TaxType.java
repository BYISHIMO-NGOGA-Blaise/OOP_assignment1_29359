package com.auca.taxtype;
import com.auca.interfaces.*; import com.auca.exceptions.ValidationException;
import java.math.BigDecimal;
public class TaxType implements Identifiable,Validatable {
 private String taxTypeId,taxCode,taxName,filingFrequency; private BigDecimal rate; private boolean active;
 public TaxType(String i,String c,String n,BigDecimal r,String f,boolean a){taxTypeId=i;taxCode=c;taxName=n;rate=r;filingFrequency=f;active=a;}
 public String getTaxTypeId(){return taxTypeId;} public String getTaxCode(){return taxCode;} public String getTaxName(){return taxName;} public BigDecimal getRate(){return rate;} public String getFilingFrequency(){return filingFrequency;} public void setActive(boolean v){active=v;}
 public String getId(){return taxTypeId;} public String getDisplayName(){return taxName;} public boolean isActive(){return active;}
 public void validate()throws ValidationException{if(taxTypeId==null||taxTypeId.trim().isEmpty())throw new ValidationException("Tax type ID is required.");if(taxCode==null||taxCode.trim().isEmpty())throw new ValidationException("Tax code is required.");if(rate==null||rate.signum()<0||rate.compareTo(new BigDecimal("100"))>0)throw new ValidationException("Tax rate must be from 0 to 100.");if(!"MONTHLY".equals(filingFrequency)&&!"QUARTERLY".equals(filingFrequency)&&!"ANNUAL".equals(filingFrequency))throw new ValidationException("Filing frequency must be MONTHLY, QUARTERLY or ANNUAL.");}
 public void printDetails(){System.out.println(getSummary());} public String getSummary(){return taxCode+" "+taxName+" "+rate+"% "+filingFrequency;}
}
