//33151070 Aadithya Sooraj
package lhmpayment;

public class Prescription extends TreatmentItem {
    
    private boolean isRepeat;
    
    public Prescription(String itemId, double baseCost, double providerCharge, CostCalculator costCalculator, boolean isRepeat)
    {
        super(itemId, baseCost, providerCharge, costCalculator);
        this.isRepeat = isRepeat;
    }
    
    @Override
    public String getItemType()
    {
        return "Prescription";
    }
    
    public boolean isRepeat()
    {
        return isRepeat;
    }
}
//33151070 Aadithya Sooraj