//33151070 Aadithya Sooraj
package lhmpayment;

public class CardPayment extends Payment{
    
    private String cardNo;
    
    public CardPayment(String paymentId, double amount, TreatmentCourse course, String cardNo)
    {
        super(paymentId, amount, course);
        this.cardNo = cardNo;
    }
    
    @Override
    public boolean process()
    {
        if (cardNo != null && cardNo.length() == 16 && amount > 0)
        {
            receiptNo  = "RCPT-" + getPaymentId();
            return true;
        }
        return false;
    }

    public String getCardNo()
    {
        return cardNo;
    }
}
//33151070 Aadithya Sooraj