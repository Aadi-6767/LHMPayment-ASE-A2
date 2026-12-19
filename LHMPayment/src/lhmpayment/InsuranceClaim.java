//33151070 Aadithya Sooraj
package lhmpayment;

public class InsuranceClaim {
    
    private String claimId;
    private double amountClaimed;
    private double amountApproved;
    private String decision;
    private InsurancePolicy policy;
    private TreatmentCourse course;
    
    public InsuranceClaim(String claimId, InsurancePolicy policy, TreatmentCourse course)
    {
        this.claimId = claimId;
        this.policy = policy;
        this.course = course;
        this.amountClaimed = course.calculateCost();
        this.amountApproved = 0;
        this.decision = "PENDING";
    }
    
    public void recordDecision(String decision, double amountApproved)
    {
        if (amountApproved <= amountClaimed)
        {
            this.decision = decision;
            this.amountApproved = amountApproved;
        }
    }
    
    public double getRemainingBalance()
    {
        return amountClaimed - amountApproved;
    }

    public String getClaimId()
    {
        return claimId;
    }

    public double getAmountClaimed()
    {
        return amountClaimed;
    }

    public double getAmountApproved()
    {
        return amountApproved;
    }

    public String getDecision()
    {
        return decision;
    }

    public InsurancePolicy getPolicy()
    {
        return policy;
    }

    public TreatmentCourse getCourse()
    {
        return course;
    }
}
//33151070 Aadithya Sooraj