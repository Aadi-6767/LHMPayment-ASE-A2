//33151070 Aadithya Sooraj
package lhmpayment;

import java.time.LocalDate;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class PaymentTest {

    private TreatmentCourse course;
    private InsurancePolicy policy;
    private Insurer aurora;

    @Before
    public void setUp()
    {
        aurora = new Insurer("INS-002", "Aurora Care");
        Client chloe = new Client("C-003", "Chloe Smith", "chloe@email.com");
        ContactPractitioner drRahman = new ContactPractitioner("P-002", "Dr Rahman");
        course = new TreatmentCourse("TC-003", chloe, drRahman, LocalDate.now(), false, 0);
        course.addItem(new Consultation("IT-006", 100, 0, new SelfFundedCost(), "Follow-up"));
        policy = new InsurancePolicy("POL-003", LocalDate.now().plusYears(1), 300, aurora, chloe);
    }

    @Test
    public void newPaymentHasNoReceipt()
    {
        CardPayment payment = new CardPayment("PAY-1", 100, course, "1234567890123456");
        assertNull(payment.getReceiptNo());
    }

    @Test
    public void validCardPaymentSucceedsWithReceipt()
    {
        CardPayment payment = new CardPayment("PAY-1", 100, course, "1234567890123456");
        assertTrue(payment.process());
        assertEquals("RCPT-PAY-1", payment.getReceiptNo());
    }

    @Test
    public void shortCardNumberFails()
    {
        CardPayment payment = new CardPayment("PAY-2", 100, course, "1234");
        assertFalse(payment.process());
        assertNull(payment.getReceiptNo());
    }

    @Test
    public void zeroAmountCardPaymentFails()
    {
        CardPayment payment = new CardPayment("PAY-3", 0, course, "1234567890123456");
        assertFalse(payment.process());
    }

    @Test
    public void insurerPaysOnlyApprovedAmount()
    {
        InsuranceClaim claim = new InsuranceClaim("CLAIM-1", policy, course);
        claim.recordDecision("APPROVED_PART", 60);
        InsurerPayment payment = new InsurerPayment("PAY-4", course, claim);
        assertEquals(60.0, payment.getAmount(), 0.001);
        assertTrue(payment.process());
        assertEquals("INS-PAY-4", payment.getReceiptNo());
    }

    @Test
    public void rejectedClaimInsurerPaymentFails()
    {
        InsuranceClaim claim = new InsuranceClaim("CLAIM-2", policy, course);
        claim.recordDecision("REJECTED", 0);
        InsurerPayment payment = new InsurerPayment("PAY-5", course, claim);
        assertFalse(payment.process());
        assertNull(payment.getReceiptNo());
    }

    @Test
    public void cannotApproveMoreThanClaimed()
    {
        InsuranceClaim claim = new InsuranceClaim("CLAIM-3", policy, course);
        claim.recordDecision("APPROVED_FULL", 999);
        assertEquals("PENDING", claim.getDecision());
        assertEquals(0.0, claim.getAmountApproved(), 0.001);
    }
}
//33151070 Aadithya Sooraj