//33151070 Aadithya Sooraj
package lhmpayment;

public class SelfFundedCost implements CostCalculator {
    
    @Override
    public double calculateCost(double amount, String itemType)
    {
        return amount;
    }
    
}
//33151070 Aadithya Sooraj