//33151070 Aadithya Sooraj
package lhmpayment;

public abstract class Payment {
    
    private String paymentId;
    protected double amount;
    protected String receiptNo;
    protected TreatmentCourse course;
    
    public Payment(String paymentId, double amount, TreatmentCourse course)
    {
        this.paymentId = paymentId;
        this.amount = amount;
        this.course = course;
        this.receiptNo = null;
    }
    
    public abstract boolean process();
    
    public String getPaymentId()
    {
        return paymentId;
    }

    public double getAmount()
    {
        return amount;
    }

    public String getReceiptNo()
    {
        return receiptNo;
    }

    public TreatmentCourse getCourse()
    {
        return course;
    }
}
//33151070 Aadithya Sooraj