//33151070 Aadithya Sooraj
package lhmpayment;

public class Medicine extends TreatmentItem{
    
    private String tabletType;
    private int quantity;
    
    public Medicine(String itemId, double baseCost, double providerCharge, CostCalculator costCalculator, String tabletType, int quantity)
    {
        super(itemId, baseCost, providerCharge, costCalculator);
        this.tabletType = tabletType;
        this.quantity = quantity;
    }
    
    @Override
    public double getCost()
    {
        return costCalculator.calculateCost((baseCost + providerCharge) * quantity, getItemType());
    }
    
    @Override
    public String getItemType()
    {
        return "Medicine";
    }

    public String getTabletType()
    {
        return tabletType;
    }

    public int getQuantity()
    {
        return quantity;
    }
}
//33151070 Aadithya Sooraj