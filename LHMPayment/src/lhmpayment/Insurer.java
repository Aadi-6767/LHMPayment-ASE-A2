//33151070 Aadithya Sooraj
package lhmpayment;

import java.util.HashMap;

public class Insurer {
    
    private String insurerId;
    private String name;
    private HashMap<String, Double> surcharges;
    
    public Insurer(String insurerId, String name)
    {
        this.insurerId = insurerId;
        this.name = name;
        this.surcharges = new HashMap<>();
    }
    
    public void setSurcharge(String itemType, double amount)
    {
        surcharges.put(itemType, amount);
    }
    
    public double getSurcharge(String itemType)
    {
        return surcharges.getOrDefault(itemType, 0.0);
    }
    
    public String getInsurerId()
    {
        return insurerId;
    }
    
    public String getName()
    {
        return name;
    }
    
    public String assessClaim(InsuranceClaim claim)
    {
        InsurancePolicy policy = claim.getPolicy();
        double cover = policy.getCoverLimit();
        double claimed = claim.getAmountClaimed();

        if (!policy.isValid() || cover <= 0)
        {
            claim.recordDecision("REJECTED", 0);
        }
        else if (claimed <= cover)
        {
            claim.recordDecision("APPROVED_FULL", claimed);
        }
        else
        {
            claim.recordDecision("APPROVED_PART", cover);
        }
        return claim.getDecision();
    }
}
//33151070 Aadithya Sooraj