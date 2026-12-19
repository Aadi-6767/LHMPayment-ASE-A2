//33151070 Aadithya Sooraj
package lhmpayment;

import java.time.LocalDate;

public class InsurancePolicy {
    
    private String policyNo;
    private LocalDate expiryDate;
    private double coverLimit;
    private Insurer insurer;
    private Client holder;
    
    public InsurancePolicy(String policyNo,  LocalDate expiryDate, double coverLimit, Insurer insurer, Client holder)
    {
        this.policyNo = policyNo;
        this.insurer = insurer;
        this.holder = holder;
        this.expiryDate = expiryDate;
        this.coverLimit = coverLimit;
    }
    
    public boolean isValid()
    {
        LocalDate today = LocalDate.now();
        return !today.isAfter(expiryDate);
    }
    
    public String getPolicyNo()
    {
        return policyNo;
    }

    public LocalDate getExpiryDate()
    {
        return expiryDate;
    }

    public double getCoverLimit()
    {
        return coverLimit;
    }

    public Insurer getInsurer()
    {
        return insurer;
    }

    public Client getHolder()
    {
        return holder;
    }
}
//33151070 Aadithya Sooraj