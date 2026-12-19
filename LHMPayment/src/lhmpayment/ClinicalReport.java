//33151070 Aadithya Sooraj
package lhmpayment;

public class ClinicalReport extends TreatmentItem{
    
    private String documentRef;
    
    public ClinicalReport(String itemId, double baseCost, double providerCharge, CostCalculator costCalculator, String documentRef)
    {
        super(itemId, baseCost, providerCharge, costCalculator);
        this.documentRef = documentRef;
    }
    
    @Override
    public String getItemType()
    {
        return "ClinicalReport";
    }
    
    public String getDocumentRef()
    {
        return documentRef;
    }
}
//33151070 Aadithya Sooraj