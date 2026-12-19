//33151070 Aadithya Sooraj
package lhmpayment;

public class InsuredCost implements CostCalculator {
    
    private Insurer insurer;
    
    public InsuredCost(Insurer insurer)
    {
        this.insurer = insurer;
    }
    
    @Override
    public double calculateCost(double amount, String itemType)
    {
        return amount + insurer.getSurcharge(itemType);
    }
}
//33151070 Aadithya Sooraj