package com.auca.main;

import com.auca.abstracts.*;
import com.auca.individualtaxpayer.*;
import com.auca.corporatetaxpayer.*;
import com.auca.revenueofficer.*;
import com.auca.taxtype.*;
import com.auca.taxobligation.*;
import com.auca.taxdeclaration.*;
import com.auca.taxassessment.*;
import com.auca.taxpayment.*;
import com.auca.penalty.*;
import com.auca.taxrefund.*;
import com.auca.taxclearance.*;
import com.auca.interfaces.*;
import com.auca.exceptions.*;
import java.util.Scanner;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class Main {
    static final Scanner IN = new Scanner(System.in);
    static IndividualTaxpayer[] individuals = new IndividualTaxpayer[100];
    static CorporateTaxpayer[] corporates = new CorporateTaxpayer[100];
    static RevenueOfficer[] officers = new RevenueOfficer[100];
    static TaxType[] taxTypes = new TaxType[100];
    static TaxObligation[] obligations = new TaxObligation[300];
    static TaxDeclaration[] declarations = new TaxDeclaration[300];
    static TaxAssessment[] assessments = new TaxAssessment[300];
    static TaxPayment[] payments = new TaxPayment[300];
    static Penalty[] penalties = new Penalty[300];
    static TaxRefund[] refunds = new TaxRefund[300];
    static TaxClearance[] clearances = new TaxClearance[300];
    static int ni,nc,no,nt,noo,nd,na,np,npen,nr,ncL;

    public static void main(String[] args) {
        while(true){
            printMenu();
            String choice=text("Select option");
            try{
                if(choice.equals("0")){System.out.println("Goodbye.");return;}
                switch(choice){
                    case "1": registerIndividual();break; case "2":registerCorporate();break;
                    case "3":registerOfficer();break; case "4":registerTaxType();break;
                    case "5":createObligation();break; case "6":fileDeclaration();break;
                    case "7":assessDeclaration();break; case "8":confirmAssessment();break;
                    case "9":viewAll();break; case "10":viewDeclarationHistory();break;
                    case "11":viewAssessmentHistory();break; case "12":recordPayment();break;
                    case "13":recordPenalty();break; case "14":refundWorkflow();break;
                    case "15":issueClearance();break; case "16":search();break;
                    case "17":updateRecord();break; case "18":taxpayerStatement();break;
                    case "19":outstanding();break; case "20":taxReports();break;
                    case "21":demonstratePolymorphism();break;
                    default:throw new ValidationException("Unknown menu option.");
                }
            }catch(Exception e){System.out.println("ERROR: "+e.getMessage());}
        }
    }
    static void printMenu(){
        System.out.println("\n================ TAX ADMINISTRATION MANAGEMENT =================");
        System.out.println(" 1 Register Individual      12 Record Tax Payment");
        System.out.println(" 2 Register Corporate       13 Calculate / Record Penalty");
        System.out.println(" 3 Register Revenue Officer 14 Request / Approve Refund");
        System.out.println(" 4 Register Tax Type        15 Request / Issue Tax Clearance");
        System.out.println(" 5 Create Tax Obligation    16 Search Record by ID / TIN");
        System.out.println(" 6 File Tax Declaration     17 Update Eligible Record");
        System.out.println(" 7 Assess Declaration       18 View Taxpayer Statement");
        System.out.println(" 8 Confirm Assessment       19 View Outstanding Balances");
        System.out.println(" 9 View All Records         20 View Tax Reports");
        System.out.println("10 Declaration History      21 Demonstrate Polymorphism");
        System.out.println("11 Assessment History       0 Exit");
    }
    static String text(String label){System.out.print(label+" : ");return IN.nextLine().trim();}
    static int integer(String label)throws NumberFormatException{
        return Integer.parseInt(text(label));
    }
    static LocalDate date(String label)throws DateTimeParseException{
        return LocalDate.parse(text(label));
    }
    static BigDecimal money(String label)throws Exception{
        BigDecimal v=new BigDecimal(text(label)).setScale(2,RoundingMode.HALF_UP);
        if(v.signum()<0||v.compareTo(new BigDecimal("999999999999.99"))>0||v.scale()>2)
            throw new ValidationException("Money must be 0 to 999999999999.99 with at most 2 decimals.");
        return v;
    }
    static RegisteredTaxpayer taxpayerByIndex(int idx)throws RecordNotFoundException{
        if(idx>=0&&idx<ni)return individuals[idx];
        idx-=ni;
        if(idx>=0&&idx<nc)return corporates[idx];
        throw new RecordNotFoundException("Taxpayer not found.");
    }

    static void registerIndividual()throws Exception{
        if(ni>=individuals.length){System.out.println("Individual capacity reached.");return;}
        System.out.println("+---------------- REGISTER INDIVIDUAL - STEP 1 OF 4 ----------------+");
        String pid=text("01 Party ID [String 4-30]");
        String fn=text("02 First name [2-60]");
        String ln=text("03 Last name [2-60]");
        String em=text("04 Email");
        String ph=text("05 Phone [10-15 digits]");
        LocalDate dob=date("06 Date birth [YYYY-MM-DD]");
        System.out.println("+---------------- STEP 2 OF 4 ----------------+");
        String tin=text("TIN [9 digits]");
        LocalDate reg=date("Registration date [YYYY-MM-DD]");
        String status=text("Status [ACTIVE/INACTIVE]").toUpperCase();
        String district=text("District"),sector=text("Sector"),office=text("Tax office");
        System.out.println("+---------------- STEP 3 OF 4 ----------------+");
        String nid=text("National ID [16 digits]");
        String occupation=text("Occupation"),business=text("Business name");
        LocalDate start=date("Business start date [YYYY-MM-DD]");
        BigDecimal turnover=money("Annual turnover");
        boolean resident=text("Resident [YES/NO]").equalsIgnoreCase("YES");
        IndividualTaxpayer x=new IndividualTaxpayer(pid,fn,ln,em,ph,dob,tin,reg,status,district,sector,office,nid,occupation,business,start,turnover,resident);
        x.validate(); uniqueTin(tin); uniqueNational(nid); uniquenessPartyDates(x);
        System.out.println("+---------------- STEP 4 OF 4 - REVIEW ----------------+");
        System.out.println("Party ID="+pid+" First="+fn+" Last="+ln+" Email="+em+" Phone="+ph+" DOB="+dob);
        System.out.println("TIN="+tin+" Registered="+reg+" Status="+status+" District="+district+" Sector="+sector+" Office="+office);
        System.out.println("National ID="+nid+" Occupation="+occupation+" Business="+business+" Start="+start+" Turnover="+turnover+" Resident="+resident);
        if(!text("1 SAVE  2 EDIT FIELD  0 CANCEL").equals("1")){System.out.println("Cancelled.");return;}
        individuals[ni++]=x;System.out.println("Individual taxpayer saved.");
    }
    static void registerCorporate()throws Exception{
        if(nc>=corporates.length){System.out.println("Corporate capacity reached.");return;}
        System.out.println("+---------------- REGISTER CORPORATE - 4 STEPS ----------------+");
        String pid=text("Party ID [4-30]"),fn=text("First name"),ln=text("Last name"),em=text("Email"),ph=text("Phone");
        LocalDate dob=date("Date birth [YYYY-MM-DD]");
        String tin=text("TIN [9 digits]"),district=text("District"),sector=text("Sector"),office=text("Tax office");
        LocalDate reg=date("Registration date");
        String status=text("Status ACTIVE/INACTIVE").toUpperCase();
        String regNo=text("Registration no [5-30 uppercase]"),legal=text("Legal name"),bs=text("Business sector"),rep=text("Representative");
        LocalDate inc=date("Incorporation date");BigDecimal turnover=money("Annual turnover");
        CorporateTaxpayer x=new CorporateTaxpayer(pid,fn,ln,em,ph,dob,tin,reg,status,district,sector,office,regNo,legal,inc,bs,rep,turnover);
        x.validate();uniqueTin(tin);uniqueCompany(regNo);companyDatesValid(x);
        System.out.println("REVIEW: "+x.getSummary()+" | Party="+fn+" "+ln+" | Email="+em+" | Phone="+ph+" | DOB="+dob);
        if(!text("1 SAVE  2 EDIT FIELD  0 CANCEL").equals("1")){System.out.println("Cancelled.");return;}
        corporates[nc++]=x;System.out.println("Corporate taxpayer saved.");
    }
    static void registerOfficer()throws Exception{
        if(no>=officers.length){System.out.println("Officer capacity reached.");return;}
        String pid=text("Party ID"),fn=text("First name"),ln=text("Last name"),em=text("Email"),ph=text("Phone");LocalDate dob=date("Date birth");
        String staff=text("Staff number"),dept=text("Department"),role=text("Role");LocalDate hire=date("Hire date");BigDecimal limit=money("Approval limit");boolean active=text("Active YES/NO").equalsIgnoreCase("YES");
        RevenueOfficer x=new RevenueOfficer(pid,fn,ln,em,ph,dob,staff,dept,role,hire,limit,active);x.validate();
        for(int i=0;i<no;i++)if(officers[i].getStaffNumber().equals(staff))throw new DuplicateRecordException("Duplicate staff number.");
        if(text("1 SAVE  0 CANCEL").equals("1")){officers[no++]=x;System.out.println("Officer saved.");}else System.out.println("Cancelled.");
    }
    static void registerTaxType()throws Exception{
        String id=text("Tax type ID"),code=text("Tax code"),name=text("Tax name");BigDecimal rate=money("Rate 0-100");String freq=text("Frequency MONTHLY/QUARTERLY/ANNUAL").toUpperCase();boolean active=text("Active YES/NO").equalsIgnoreCase("YES");
        for(int i=0;i<nt;i++)if(taxTypes[i].getTaxCode().equals(code))throw new DuplicateRecordException("Duplicate tax code.");
        TaxType x=new TaxType(id,code,name,rate,freq,active);x.validate();
        if(text("1 SAVE  0 CANCEL").equals("1")){taxTypes[nt++]=x;System.out.println("Tax type saved.");}else System.out.println("Cancelled.");
    }

    static void uniqueTin(String tin)throws Exception{
        for(int i=0;i<ni;i++)if(individuals[i].getTin().equals(tin))throw new DuplicateRecordException("Duplicate TIN.");
        for(int i=0;i<nc;i++)if(corporates[i].getTin().equals(tin))throw new DuplicateRecordException("Duplicate TIN.");
    }
    static void uniqueNational(String id)throws Exception{
        for(int i=0;i<ni;i++)if(individuals[i].getNationalId().equals(id))throw new DuplicateRecordException("Duplicate national ID.");
    }
    static void uniqueCompany(String no)throws Exception{
        for(int i=0;i<nc;i++)if(corporates[i].getCompanyRegistrationNo().equals(no))throw new DuplicateRecordException("Duplicate company registration number.");
    }
    static void uniquenessPartyDates(IndividualTaxpayer x)throws Exception{
        if(x.getDateOfBirth()==null||x.getRegistrationDate()==null||!x.getDateOfBirth().isBefore(x.getRegistrationDate()))
            throw new ValidationException("Birth date must precede registration.");
        if(x.getBusinessStartDate()!=null&&!x.getBusinessStartDate().isBefore(x.getRegistrationDate()))
            throw new ValidationException("Business start date must precede registration.");
    }
    static void companyDatesValid(CorporateTaxpayer x)throws Exception{
        if(!x.getDateOfBirth().isBefore(x.getRegistrationDate())||!x.getIncorporationDate().isBefore(x.getRegistrationDate()))
            throw new ValidationException("Birth/incorporation date must precede registration.");
    }
    static TaxType chooseTaxType()throws Exception{
        if(nt==0)throw new PrerequisiteMissingException("No active tax type exists.");
        for(int i=0;i<nt;i++)System.out.println(i+") "+taxTypes[i].getSummary());
        return taxTypes[integer("Choose tax type number")];
    }
    static RegisteredTaxpayer chooseTaxpayer()throws Exception{
        if(ni==0&&nc==0)throw new PrerequisiteMissingException("No taxpayer exists.");
        for(int i=0;i<ni;i++)System.out.println(i+") "+individuals[i].getSummary());
        for(int i=0;i<nc;i++)System.out.println((ni+i)+") "+corporates[i].getSummary());
        return taxpayerByIndex(integer("Choose taxpayer number"));
    }

    static void createObligation()throws Exception{
        RegisteredTaxpayer t=chooseTaxpayer();TaxType tt=chooseTaxType();
        if(!t.isActive()||!tt.isActive())throw new PrerequisiteMissingException("Taxpayer and tax type must be active.");
        String id=text("Obligation ID");LocalDate start=date("Period start"),end=date("Period end"),due=date("Due date");
        TaxObligation x=new TaxObligation(id,t,tt,start,end,due);x.validate();
        for(int i=0;i<noo;i++)if(obligations[i].getTaxpayer()==t&&obligations[i].getTaxType()==tt&&
            start.isBefore(obligations[i].getPeriodEnd().plusDays(1))&&end.isAfter(obligations[i].getPeriodStart().minusDays(1)))
            throw new InvalidTaxPeriodException("Overlapping obligation.");
        if(text("1 SAVE 0 CANCEL").equals("1")){obligations[noo++]=x;System.out.println("Obligation saved.");}else System.out.println("Cancelled.");
    }
    static void fileDeclaration()throws Exception{
        if(noo==0)throw new PrerequisiteMissingException("No obligation exists.");
        for(int i=0;i<noo;i++)System.out.println(i+") "+obligations[i].getSummary());
        TaxObligation o=obligations[integer("Choose obligation")];
        for(int i=0;i<nd;i++)if(declarations[i].getObligation()==o&&declarations[i].isActive())
            throw new InvalidStatusTransitionException("An active declaration already exists.");
        String id=text("Declaration ID");LocalDate filing=date("Filing date");if(filing.isAfter(LocalDate.now()))throw new ValidationException("Future filing date is not allowed.");
        BigDecimal ta=money("Taxable amount"),dt=money("Declared tax");
        BigDecimal expected=ta.multiply(o.getTaxType().getRate()).divide(new BigDecimal("100"),2,RoundingMode.HALF_UP);
        if(dt.subtract(expected).abs().compareTo(new BigDecimal("0.01"))>0)
            throw new InvalidTaxCalculationException("Declared tax must equal "+expected+" within 0.01.");
        String status=filing.isAfter(o.getDueDate())?"LATE":"FILED";
        TaxDeclaration x=new TaxDeclaration(id,o,filing,ta,dt,status);
        x.validate();
        for(int i=0;i<nd;i++)if(declarations[i].getDeclarationId().equals(id))throw new DuplicateRecordException("Duplicate declaration ID.");
        if(text("1 SAVE 0 CANCEL").equals("1")){declarations[nd++]=x;System.out.println("Declaration filed: "+status);}else System.out.println("Cancelled.");
    }
    static void assessDeclaration()throws Exception{
        if(nd==0)throw new PrerequisiteMissingException("No declaration exists.");
        for(int i=0;i<nd;i++)System.out.println(i+") "+declarations[i].getSummary());
        TaxDeclaration d=declarations[integer("Choose declaration")];
        if(!d.getStatus().equals("FILED")&&!d.getStatus().equals("LATE"))throw new InvalidStatusTransitionException("Rejected declaration cannot be assessed.");
        String id=text("Assessment ID");BigDecimal assessed=money("Assessed tax"),adjustment=money("Adjustment amount");
        LocalDate date=date("Assessment date");TaxAssessment x=new TaxAssessment(id,d,assessed,adjustment,date,"DRAFT");
        x.validate();if(adjustment.signum()<0)throw new ValidationException("Adjustment cannot be negative.");
        if(text("1 SAVE 0 CANCEL").equals("1")){assessments[na++]=x;d.setStatus("ASSESSED");System.out.println("Assessment created.");}else System.out.println("Cancelled.");
    }
    static void confirmAssessment()throws Exception{
        if(na==0)throw new RecordNotFoundException("No assessment exists.");
        for(int i=0;i<na;i++)System.out.println(i+") "+assessments[i].getSummary());
        TaxAssessment a=assessments[integer("Choose assessment")];
        if(!a.getStatus().equals("DRAFT"))throw new InvalidStatusTransitionException("Only DRAFT assessment can be confirmed.");
        a.setStatus("CONFIRMED");System.out.println("Assessment confirmed.");
    }

    static void recordPayment()throws Exception{
        if(na==0)throw new PrerequisiteMissingException("No assessment exists.");
        for(int i=0;i<na;i++)System.out.println(i+") "+assessments[i].getSummary());
        TaxAssessment a=assessments[integer("Choose assessment")];
        if(!"CONFIRMED".equals(a.getStatus()))throw new InvalidStatusTransitionException("Assessment must be CONFIRMED.");
        String id=text("Payment ID"),ref=text("Payment reference");BigDecimal amount=money("Payment amount");LocalDate date=date("Payment date");
        if(date.isAfter(LocalDate.now()))throw new ValidationException("Future payment date is not allowed.");
        if(amount.signum()<=0)throw new ValidationException("Payment amount must be greater than zero.");
        for(int i=0;i<np;i++)if(payments[i].getPaymentReference().equals(ref))throw new DuplicateRecordException("Duplicate payment reference.");
        if(amount.compareTo(balance(a))>0)throw new ValidationException("Payment exceeds outstanding balance.");
        String method=text("Payment method");
        TaxPayment x=new TaxPayment(id,a,ref,amount,date,method);x.validate();
        if(text("1 SAVE 0 CANCEL").equals("1")){payments[np++]=x;System.out.println("Payment saved.");}else System.out.println("Cancelled.");
    }
    static BigDecimal balance(TaxAssessment a){
        BigDecimal v=a.getTotal();
        for(int i=0;i<npen;i++)if(penalties[i].getObligation()==a.getDeclaration().getObligation())v=v.add(penalties[i].getPenaltyAmount());
        for(int i=0;i<np;i++)if(payments[i].getAssessment()==a)v=v.subtract(payments[i].getAmount());
        return v.signum()<0?BigDecimal.ZERO:v;
    }
    static void recordPenalty()throws Exception{
        if(noo==0)throw new PrerequisiteMissingException("No obligation exists.");
        for(int i=0;i<noo;i++)System.out.println(i+") "+obligations[i].getSummary());
        TaxObligation o=obligations[integer("Choose obligation")];String type=text("Penalty type");
        for(int i=0;i<npen;i++)if(penalties[i].getObligation()==o&&penalties[i].getPenaltyType().equals(type))
            throw new DuplicateRecordException("Penalty is already recorded.");
        BigDecimal base=money("Base amount"),rate=new BigDecimal("5");
        BigDecimal amount=base.multiply(rate).divide(new BigDecimal("100"),2,RoundingMode.HALF_UP);
        Penalty x=new Penalty(text("Penalty ID"),o,type,base,rate,amount);x.validate();
        if(text("1 SAVE 0 CANCEL").equals("1")){penalties[npen++]=x;System.out.println("Penalty "+amount+" saved.");}else System.out.println("Cancelled.");
    }

    static void refundWorkflow()throws Exception{
        if(na==0)throw new PrerequisiteMissingException("No assessment exists.");
        for(int i=0;i<na;i++)System.out.println(i+") "+assessments[i].getSummary());
        TaxAssessment a=assessments[integer("Choose assessment")];
        RegisteredTaxpayer t=a.getDeclaration().getObligation().getTaxpayer();
        BigDecimal paid=BigDecimal.ZERO;
        for(int i=0;i<np;i++)if(payments[i].getAssessment()==a)paid=paid.add(payments[i].getAmount());
        BigDecimal overpaid=paid.subtract(a.getTotal().add(penaltiesFor(a)));
        if(overpaid.signum()<=0)throw new OverpaymentException("No verified overpayment exists.");
        for(int i=0;i<nr;i++)if(refunds[i].getAssessment()==a&&"PENDING".equals(refunds[i].getStatus()))
            throw new DuplicateRecordException("Pending refund already exists.");
        String id=text("Refund ID");BigDecimal amount=money("Refund amount");LocalDate date=date("Request date");
        if(amount.signum()<0||amount.compareTo(overpaid)>0)throw new OverpaymentException("Refund cannot exceed verified overpayment.");
        TaxRefund r=new TaxRefund(id,t,a,amount,date,"PENDING");r.validate();
        if(text("1 SAVE 2 APPROVE 0 CANCEL").equals("0")){System.out.println("Cancelled.");return;}
        String action=text("1 APPROVE 0 LEAVE PENDING");
        if(action.equals("1")){
            if(no==0)throw new PrerequisiteMissingException("No revenue officer exists.");
            for(int i=0;i<no;i++)System.out.println(i+") "+officers[i].getSummary());
            RevenueOfficer o=officers[integer("Choose approving officer")];
            if(!o.isActive())throw new UnauthorizedApprovalException("Officer is inactive.");
            if(amount.compareTo(o.getApprovalLimit())>0)throw new UnauthorizedApprovalException("Refund exceeds officer approval limit.");
            r.setStatus("APPROVED");
        }
        for(int i=0;i<nr;i++)if(refunds[i].getRefundId().equals(id))throw new DuplicateRecordException("Duplicate refund ID.");
        refunds[nr++]=r;System.out.println("Refund "+r.getStatus()+".");
    }
    static BigDecimal penaltiesFor(TaxAssessment a){
        BigDecimal v=BigDecimal.ZERO;
        for(int i=0;i<npen;i++)if(penalties[i].getObligation()==a.getDeclaration().getObligation())v=v.add(penalties[i].getPenaltyAmount());
        return v;
    }
    static void issueClearance()throws Exception{
        RegisteredTaxpayer t=chooseTaxpayer();
        if(!t.isActive())throw new InvalidStatusTransitionException("Taxpayer must be active.");
        for(int i=0;i<nd;i++)if(declarations[i].getObligation().getTaxpayer()==t&&
            ("DRAFT".equals(declarations[i].getStatus())||"FILED".equals(declarations[i].getStatus())||"LATE".equals(declarations[i].getStatus())))
            throw new InvalidStatusTransitionException("Unresolved declaration exists.");
        for(int i=0;i<noo;i++)if(obligations[i].getTaxpayer()==t&&LocalDate.now().isAfter(obligations[i].getDueDate())){
            boolean unpaid=false;
            for(int j=0;j<na;j++)if(assessments[j].getDeclaration().getObligation()==obligations[i]&&
                assessments[j].getStatus().equals("CONFIRMED")&&balance(assessments[j]).signum()>0)unpaid=true;
            if(unpaid)throw new InvalidStatusTransitionException("Overdue unpaid obligation exists.");
        }
        String id=text("Clearance ID");LocalDate request=date("Request date"),expiry=date("Expiry date");
        if(expiry.isBefore(request)||!expiry.isAfter(request))throw new ValidationException("Expiry must be after request date.");
        if(no==0)throw new PrerequisiteMissingException("No revenue officer exists.");
        for(int i=0;i<no;i++)System.out.println(i+") "+officers[i].getSummary());
        RevenueOfficer o=officers[integer("Choose approving officer")];if(!o.isActive())throw new UnauthorizedApprovalException("Officer is inactive.");
        TaxClearance c=new TaxClearance(id,t,request,expiry,"APPROVED",o);c.validate();
        if(text("1 SAVE 0 CANCEL").equals("1")){clearances[ncL++]=c;System.out.println("Tax clearance APPROVED.");}else System.out.println("Cancelled.");
    }
    static void search()throws Exception{
        String key=text("Search ID or TIN");
        boolean found=false;
        for(int i=0;i<ni;i++)if(individuals[i].getId().equals(key)||individuals[i].getTin().equals(key)){individuals[i].printDetails();found=true;}
        for(int i=0;i<nc;i++)if(corporates[i].getId().equals(key)||corporates[i].getTin().equals(key)){corporates[i].printDetails();found=true;}
        for(int i=0;i<nt;i++)if(taxTypes[i].getId().equals(key)){taxTypes[i].printDetails();found=true;}
        if(!found)throw new RecordNotFoundException("No record found.");
    }
    static void updateRecord()throws Exception{
        RegisteredTaxpayer t=chooseTaxpayer();t.printDetails();
        String field=text("Update [1 Email 2 Phone 3 Status 0 Cancel]");
        if(field.equals("1"))t.validate();
        if(field.equals("1")){String v=text("New email");t.setEmail(v);}
        else if(field.equals("2"))t.setPhoneNumber(text("New phone"));
        else if(field.equals("3"))t.setTaxpayerStatus(text("ACTIVE/INACTIVE").toUpperCase());
        else {System.out.println("Cancelled.");return;}
        t.validate();System.out.println("Record updated.");
    }
    static void viewAll(){
        for(int i=0;i<ni;i++)individuals[i].printDetails();
        for(int i=0;i<nc;i++)corporates[i].printDetails();
        for(int i=0;i<no;i++)officers[i].printDetails();
        for(int i=0;i<nt;i++)taxTypes[i].printDetails();
        for(int i=0;i<noo;i++)obligations[i].printDetails();
        for(int i=0;i<nd;i++)declarations[i].printDetails();
        for(int i=0;i<na;i++)assessments[i].printDetails();
    }
    static void viewDeclarationHistory(){
        for(int i=0;i<nd;i++)System.out.println(declarations[i].getSummary());
    }
    static void viewAssessmentHistory(){
        for(int i=0;i<na;i++)System.out.println(assessments[i].getSummary());
    }
    static void taxpayerStatement()throws Exception{
        RegisteredTaxpayer t=chooseTaxpayer();System.out.println("Statement for "+t.getDisplayName());
        for(int i=0;i<noo;i++)if(obligations[i].getTaxpayer()==t)System.out.println(obligations[i].getSummary());
        for(int i=0;i<na;i++)if(assessments[i].getDeclaration().getObligation().getTaxpayer()==t)
            System.out.println(assessments[i].getSummary()+" Balance="+balance(assessments[i]));
    }
    static void outstanding(){
        BigDecimal total=BigDecimal.ZERO;
        for(int i=0;i<na;i++)if(assessments[i].getStatus().equals("CONFIRMED")){
            BigDecimal b=balance(assessments[i]);if(b.signum()>0){System.out.println(assessments[i].getId()+" "+b);total=total.add(b);}
        }
        System.out.println("Total outstanding: "+total);
    }
    static void taxReports(){
        BigDecimal assessed=BigDecimal.ZERO,paid=BigDecimal.ZERO,penalty=BigDecimal.ZERO;
        for(int i=0;i<na;i++)assessed=assessed.add(assessments[i].getTotal());
        for(int i=0;i<np;i++)paid=paid.add(payments[i].getAmount());
        for(int i=0;i<npen;i++)penalty=penalty.add(penalties[i].getPenaltyAmount());
        System.out.println("Assessed: "+assessed+" | Paid: "+paid+" | Penalties: "+penalty);
    }
    static void demonstratePolymorphism(){
        TaxParty[] parties=new TaxParty[ni+nc+no];
        int n=0;for(int i=0;i<ni;i++)parties[n++]=individuals[i];for(int i=0;i<nc;i++)parties[n++]=corporates[i];for(int i=0;i<no;i++)parties[n++]=officers[i];
        System.out.println("TaxParty polymorphism:");
        for(int i=0;i<n;i++)System.out.println(parties[i].getSummary());
        Identifiable[] ids=new Identifiable[n+nt];
        int m=0;for(int i=0;i<n;i++)ids[m++]=parties[i];for(int i=0;i<nt;i++)ids[m++]=taxTypes[i];
        System.out.println("Identifiable polymorphism:");
        for(int i=0;i<m;i++)System.out.println(ids[i].getId()+" - "+ids[i].getDisplayName()+" active="+ids[i].isActive());
    }
}
