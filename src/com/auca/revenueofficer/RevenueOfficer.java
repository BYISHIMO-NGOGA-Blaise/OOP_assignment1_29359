package com.auca.revenueofficer;
import com.auca.abstracts.TaxParty; import com.auca.exceptions.ValidationException;
import java.math.BigDecimal; import java.time.LocalDate;
public class RevenueOfficer extends TaxParty {
    private String staffNumber; private String department; private String role; private LocalDate hireDate; private BigDecimal approvalLimit; private boolean active;
    public RevenueOfficer(String p,String f,String l,String e,String ph,LocalDate dob,String staff,String dep,String role,LocalDate hire,BigDecimal limit,boolean active){
        super(p,f,l,e,ph,dob); staffNumber=staff; department=dep; this.role=role; hireDate=hire; approvalLimit=limit; this.active=active;}
    public String getStaffNumber(){return staffNumber;} public void setStaffNumber(String v){staffNumber=v;}
    public String getDepartment(){return department;} public void setDepartment(String v){department=v;}
    public String getRole(){return role;} public void setRole(String v){role=v;}
    public LocalDate getHireDate(){return hireDate;} public void setHireDate(LocalDate v){hireDate=v;}
    public BigDecimal getApprovalLimit(){return approvalLimit;} public void setApprovalLimit(BigDecimal v){approvalLimit=v;}
    public void setActive(boolean v){active=v;} public boolean isActive(){return active;}
    public void validate() throws ValidationException {
        super.validate();
        if(staffNumber==null || staffNumber.trim().isEmpty()) throw new ValidationException("Staff number is required.");
        if(department==null || department.trim().isEmpty() || role==null || role.trim().isEmpty()) throw new ValidationException("Department and role are required.");
        if(hireDate==null || approvalLimit==null || approvalLimit.signum()<0) throw new ValidationException("Valid hire date and approval limit are required.");
    }
    public String getDisplayName(){return getFirstName()+" "+getLastName()+" ("+role+")";}
    public void printDetails(){System.out.println(getSummary());}
    public String getSummary(){return "Officer "+getDisplayName()+" - staff "+staffNumber+" - limit "+approvalLimit;}
}
