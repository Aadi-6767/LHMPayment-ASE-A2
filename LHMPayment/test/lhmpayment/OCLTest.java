//33151070 Aadithya Sooraj
package lhmpayment;

import java.time.LocalDate;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class OCLTest {

    private Client chloe;
    private ContactPractitioner drRahman;
    private Insurer aurora;
    private TreatmentCourse course;

    @Before
    public void setUp()
    {
        chloe = new Client("C-003", "Chloe Smith", "chloe@email.com");
        drRahman = new ContactPractitioner("P-002", "Dr Rahman");
        aurora = new Insurer("INS-002", "Aurora Care");
        aurora.setSurcharge("Operation", 80);
        course = new TreatmentCourse("TC-003", chloe, drRahman, LocalDate.now(), true, 50);
        course.addItem(new Operation("IT-005", 800, 0, new InsuredCost(aurora), "Shoulder surgery"));
        course.addItem(new Consultation("IT-006", 100, 0, new InsuredCost(aurora), "Follow-up"));
    }

    @Test
    public void invCourseHasAtLeastOneItem()
    {
        assertTrue(OCL.courseHasItems(course));
        TreatmentCourse empty = new TreatmentCourse("TC-X", chloe, drRahman, LocalDate.now(), false, 0);
        assertFalse(OCL.courseHasItems(empty));
    }

    @Test
    public void postCalculateCostIsSumPlusRestartFee()
    {
        double result = course.calculateCost();
        assertEquals(1030.0, result, 0.001);
        assertTrue(OCL.calculateCostPost(course, result));
    }

    @Test
    public void invEstimateStatusAlwaysValid()
    {
        Estimate e = drRahman.prepareEstimate(course);
        assertTrue(OCL.estimateStatusValid(e));
        e.reject();
        assertTrue(OCL.estimateStatusValid(e));
    }

    @Test
    public void invAtMostOneAcceptedEstimate()
    {
        Estimate first = drRahman.prepareEstimate(course);
        first.reject();
        Estimate second = drRahman.prepareEstimate(course);
        second.accept();
        assertTrue(OCL.atMostOneAcceptedEstimate(course));
    }

    @Test
    public void postAssessClaimDecisionAndApprovedWithinClaimed()
    {
        InsurancePolicy policy = new InsurancePolicy("POL-003", LocalDate.now().plusYears(1), 300, aurora, chloe);
        InsuranceClaim claim = new InsuranceClaim("CLAIM-1", policy, course);
        String result = aurora.assessClaim(claim);
        assertTrue(OCL.assessClaimPost(claim, result));
        assertTrue(OCL.coverNotNegative(policy));
    }

    @Test
    public void invClaimIsOnTheClientsOwnPolicy()
    {
        InsurancePolicy own = new InsurancePolicy("POL-003", LocalDate.now().plusYears(1), 300, aurora, chloe);
        Client ben = new Client("C-002", "Ben Carter", "ben@email.com");
        InsurancePolicy other = new InsurancePolicy("POL-001", LocalDate.now().plusYears(1), 5000, aurora, ben);
        assertTrue(OCL.claimOnOwnPolicy(new InsuranceClaim("CLAIM-1", own, course)));
        assertFalse(OCL.claimOnOwnPolicy(new InsuranceClaim("CLAIM-2", other, course)));
    }

    @Test
    public void preAndPostPayInFull()
    {
        LHMPaymentSystem system = new LHMPaymentSystem();
        system.addClient(chloe);
        system.addCourse(course);
        Estimate e = drRahman.prepareEstimate(course);
        assertFalse(OCL.payInFullPre(course));
        system.acceptEstimate(e.getEstimateId());
        assertTrue(OCL.payInFullPre(course));
        Payment payment = system.payInFull("TC-003", "1234567890123456");
        assertTrue(OCL.payInFullPost(course, payment));
        assertFalse(OCL.payInFullPre(course));
    }
}
//33151070 Aadithya Sooraj