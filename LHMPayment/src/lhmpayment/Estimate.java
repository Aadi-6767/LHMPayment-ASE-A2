//33151070 Aadithya Sooraj
package lhmpayment;

public class Estimate {
    
    private String estimateId;
    private double amount;
    private String status;
    
    public Estimate(String estimateId, double amount)
    {
        this.estimateId = estimateId;
        this.amount = amount;
        this.status = "PENDING";
    }
    
    public void accept()
    {
        if (status.equals("PENDING"))
        {
            status = "ACCEPTED";
        }
    }
    
    public void reject()
    {
        if (status.equals("PENDING"))
        {
            status = "REJECTED";
        }
    } //33151070 Aadithya Sooraj
    
    public String getEstimateId()
    {
        return estimateId; 
    }
    
    public double getAmount()
    {
        return amount;
    }
    
    public String getStatus()
    {
        return status;
    }
}
//33151070 Aadithya Sooraj