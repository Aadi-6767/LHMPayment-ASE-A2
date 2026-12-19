//33151070 Aadithya Sooraj
package lhmpayment;

public class InsurerPayment extends Payment{
    
    private InsuranceClaim claim;
    
    public InsurerPayment(String paymentId, TreatmentCourse course, InsuranceClaim claim)
    {
        super(paymentId, claim.getAmountApproved(), course);
        this.claim = claim;
    }
    
    @Override
    public boolean process()
    {
        if (amount > 0)
        {
            receiptNo = "INS-" + getPaymentId();
            return true;
        }
        return false;
    }

    public InsuranceClaim getClaim()
    {
        return claim;
    }
}
//33151070 Aadithya Sooraj