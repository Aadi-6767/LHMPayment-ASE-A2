//33151070 Aadithya Sooraj
package lhmpayment;

import java.time.LocalDate;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class InsurerTest {

    private Insurer aurora;
    private Client chloe;
    private TreatmentCourse course;

    @Before
    public void setUp()
    {
        aurora = new Insurer("INS-002", "Aurora Care");
        aurora.setSurcharge("Operation", 80);
        chloe = new Client("C-003", "Chloe Smith", "chloe@email.com");
        ContactPractitioner drRahman = new ContactPractitioner("P-002", "Dr Rahman");
        course = new TreatmentCourse("TC-003", chloe, drRahman, LocalDate.now(), false, 0);
        course.addItem(new Operation("IT-005", 800, 0, new InsuredCost(aurora), "Shoulder surgery"));
        course.addItem(new Consultation("IT-006", 100, 0, new InsuredCost(aurora), "Follow-up"));
    }

    private InsuranceClaim claimWith(double cover, LocalDate expiry)
    {
        InsurancePolicy policy = new InsurancePolicy("POL-X", expiry, cover, aurora, chloe);
        return new InsuranceClaim("CLAIM-1", policy, course);
    }

    @Test
    public void surchargeIsStoredPerItemType()
    {
        assertEquals(80.0, aurora.getSurcharge("Operation"), 0.001);
    }

    @Test
    public void missingSurchargeIsZero()
    {
        assertEquals(0.0, aurora.getSurcharge("Consultation"), 0.001);
    }

    @Test
    public void claimWithinCoverIsApprovedInFull()
    {
        InsuranceClaim claim = claimWith(5000, LocalDate.now().plusYears(1));
        assertEquals("APPROVED_FULL", aurora.assessClaim(claim));
        assertEquals(980.0, claim.getAmountApproved(), 0.001);
        assertEquals(0.0, claim.getRemainingBalance(), 0.001);
    }

    @Test
    public void claimAboveCoverIsApprovedInPart()
    {
        InsuranceClaim claim = claimWith(300, LocalDate.now().plusYears(1));
        assertEquals("APPROVED_PART", aurora.assessClaim(claim));
        assertEquals(300.0, claim.getAmountApproved(), 0.001);
        assertEquals(680.0, claim.getRemainingBalance(), 0.001);
    }

    @Test
    public void claimEqualToCoverIsApprovedInFull()
    {
        InsuranceClaim claim = claimWith(980, LocalDate.now().plusYears(1));
        assertEquals("APPROVED_FULL", aurora.assessClaim(claim));
    }//33151070 Aadithya Sooraj

    @Test
    public void zeroCoverIsRejected()
    {
        InsuranceClaim claim = claimWith(0, LocalDate.now().plusYears(1));
        assertEquals("REJECTED", aurora.assessClaim(claim));
        assertEquals(980.0, claim.getRemainingBalance(), 0.001);
    }

    @Test
    public void expiredPolicyIsRejected()
    {
        InsuranceClaim claim = claimWith(5000, LocalDate.now().minusDays(1));
        assertEquals("REJECTED", aurora.assessClaim(claim));
        assertEquals(0.0, claim.getAmountApproved(), 0.001);
    }
}
//33151070 Aadithya Sooraj