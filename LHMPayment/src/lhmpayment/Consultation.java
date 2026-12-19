//33151070 Aadithya Sooraj
package lhmpayment;

public class Consultation extends TreatmentItem{
    
    private String consultationType;
    
    public Consultation(String itemId, double baseCost, double providerCharge, CostCalculator costCalculator, String consultationType)
    {
        super(itemId, baseCost, providerCharge, costCalculator);
        this.consultationType = consultationType;
    }
    
    @Override
    public String getItemType()
    {
        return "Consultation";
    }
    
    public String getConsultationType()
    {
        return consultationType;
    }
}
//33151070 Aadithya Sooraj