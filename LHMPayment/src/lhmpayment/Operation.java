//33151070 Aadithya Sooraj
package lhmpayment;

public class Operation extends TreatmentItem {
    
    private String operationType;
    
    public Operation(String itemId, double baseCost, double providerCharge, CostCalculator costCalculator, String operationType)
    {
        super(itemId, baseCost, providerCharge, costCalculator);
        this.operationType = operationType;
    }
    
    @Override
    public String getItemType()
    {
        return "Operation";
    }
    
    public String getOperationType()
    {
        return operationType;
    }
}
//33151070 Aadithya Sooraj