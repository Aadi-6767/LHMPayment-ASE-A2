//33151070 Aadithya Sooraj
package lhmpayment;

public abstract class TreatmentItem {
    
    private String itemId;
    protected double baseCost;
    protected double providerCharge;
    protected CostCalculator costCalculator;
    
    public TreatmentItem(String itemId, double baseCost, double providerCharge, CostCalculator costCalculator)
    {
        this.itemId = itemId;
        this.baseCost = baseCost;
        this.providerCharge = providerCharge;
        this.costCalculator = costCalculator;
    }
    
    public double getCost()
            {
                return costCalculator.calculateCost(baseCost + providerCharge, getItemType());
            }
    
    public abstract String getItemType();
    
    public void setCostCalculator(CostCalculator costCalculator)
    {
        this.costCalculator = costCalculator;
    }
    
    public String getItemId()
    {
        return itemId;
    }

    public double getBaseCost()
    {
        return baseCost;
    }

    public double getProviderCharge()
    {
        return providerCharge;
    }
}
//33151070 Aadithya Sooraj