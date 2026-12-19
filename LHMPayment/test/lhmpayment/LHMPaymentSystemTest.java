//33151070 Aadithya Sooraj
package lhmpayment;

import java.time.LocalDate;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class LHMPaymentSystemTest {

    private static final String GOOD_CARD = "1234567890123456";
    private static final String BAD_CARD = "1234";

    private LHMPaymentSystem system;
    private Client amira, ben, chloe, daniel, farid;
    private ContactPractitioner drPatel;
    private TreatmentCourse tc1, tc2, tc3, tc4, tc6;

    @Before
    public void setUp()
    {
        system = new LHMPaymentSystem();

        amira  = new Client("C-001", "Amira Hassan", "amira@email.com");
        ben    = new Client("C-002", "Ben Carter", "ben@email.com");
        chloe  = new Client("C-003", "Chloe Smith", "chloe@email.com");
        daniel = new Client("C-004", "Daniel Wong", "daniel@email.com");
        farid  = new Client("C-006", "Farid Khan", "farid@email.com");
        Client[] clients = {amira, ben, chloe, daniel, farid};
        for (Client c : clients)
        {
            system.addClient(c);
        }

        drPatel = new ContactPractitioner("P-001", "Dr Patel");

        Insurer meridian = new Insurer("INS-001", "Meridian Health");
        meridian.setSurcharge("Operation", 50);
        meridian.setSurcharge("Consultation", 10);
        Insurer aurora = new Insurer("INS-002", "Aurora Care");
        aurora.setSurcharge("Operation", 80);
        system.addInsurer(meridian);
        system.addInsurer(aurora);

        LocalDate nextYear = LocalDate.now().plusYears(1);
        system.addPolicy(new InsurancePolicy("POL-001", nextYear, 5000, meridian, ben));
        system.addPolicy(new InsurancePolicy("POL-002", nextYear, 0, meridian, farid));
        system.addPolicy(new InsurancePolicy("POL-003", nextYear, 300, aurora, chloe));
        system.addPolicy(new InsurancePolicy("POL-004", LocalDate.now().minusDays(1), 1000, aurora, daniel));

        CostCalculator selfFunded = new SelfFundedCost();
        CostCalculator meridianCost = new InsuredCost(meridian);
        CostCalculator auroraCost = new InsuredCost(aurora);
        LocalDate today = LocalDate.now();

        tc1 = new TreatmentCourse("TC-001", amira, drPatel, today, false, 0);
        tc1.addItem(new Consultation("IT-001", 100, 0, selfFunded, "Check-up"));
        tc1.addItem(new Operation("IT-002", 400, 0, selfFunded, "Knee surgery"));

        tc2 = new TreatmentCourse("TC-002", ben, drPatel, today, false, 0);
        tc2.addItem(new Consultation("IT-003", 100, 0, meridianCost, "Check-up"));
        tc2.addItem(new Operation("IT-004", 400, 0, meridianCost, "Knee surgery"));

        tc3 = new TreatmentCourse("TC-003", chloe, drPatel, today, false, 0);
        tc3.addItem(new Operation("IT-005", 800, 0, auroraCost, "Shoulder surgery"));
        tc3.addItem(new Consultation("IT-006", 100, 0, auroraCost, "Follow-up"));

        tc4 = new TreatmentCourse("TC-004", daniel, drPatel, today, false, 0);
        tc4.addItem(new Consultation("IT-007", 100, 0, auroraCost, "Check-up"));
        tc4.addItem(new ClinicalReport("IT-008", 50, 0, auroraCost, "DOC-0041"));

        tc6 = new TreatmentCourse("TC-006", farid, drPatel, today, false, 0);
        tc6.addItem(new Operation("IT-011", 300, 0, meridianCost, "Minor surgery"));
        tc6.addItem(new Prescription("IT-012", 20, 0, meridianCost, true));

        TreatmentCourse[] courses = {tc1, tc2, tc3, tc4, tc6};
        for (TreatmentCourse tc : courses)
        {
            system.addCourse(tc);
        }
    }//33151070 Aadithya Sooraj

    private void agreeEstimate(TreatmentCourse course)
    {
        Estimate estimate = drPatel.prepareEstimate(course);
        system.acceptEstimate(estimate.getEstimateId());
    }

    @Test
    public void findsExistingCourse()
    {
        assertSame(tc1, system.findTreatmentCourse("TC-001"));
    }

    @Test
    public void unknownCourseIsNotRecognised()
    {
        assertNull(system.findTreatmentCourse("TC-999"));
        assertEquals(0.0, system.calculateTreatmentCost("TC-999"), 0.001);
    }

    @Test
    public void calculatesCostsIncludingSurcharges()
    {
        assertEquals(500.0, system.calculateTreatmentCost("TC-001"), 0.001);
        assertEquals(560.0, system.calculateTreatmentCost("TC-002"), 0.001);
        assertEquals(980.0, system.calculateTreatmentCost("TC-003"), 0.001);
    }

    @Test
    public void rejectAndReviseEstimate()
    {
        Estimate first = drPatel.prepareEstimate(tc1);
        system.rejectEstimate(first.getEstimateId());
        Estimate revised = system.reviseEstimate("TC-001");
        assertEquals("REJECTED", first.getStatus());
        assertEquals("PENDING", revised.getStatus());
        assertEquals("EST-TC-001-2", revised.getEstimateId());
    }

    @Test
    public void payInFullMarksCourseAsPaid()
    {
        agreeEstimate(tc1);
        Payment payment = system.payInFull("TC-001", GOOD_CARD);
        assertEquals(500.0, payment.getAmount(), 0.001);
        assertNotNull(payment.getReceiptNo());
        assertTrue(tc1.isPaid());
    }

    @Test
    public void cannotPayWithoutAcceptedEstimate()
    {
        drPatel.prepareEstimate(tc1);
        assertNull(system.payInFull("TC-001", GOOD_CARD));
        assertFalse(tc1.isPaid());
    }

    @Test
    public void cannotPayTwice()
    {
        agreeEstimate(tc1);
        system.payInFull("TC-001", GOOD_CARD);
        assertNull(system.payInFull("TC-001", GOOD_CARD));
    } //33151070 Aadithya Sooraj

    @Test
    public void failedCardLeavesCourseUnpaid()
    {
        agreeEstimate(tc1);
        Payment payment = system.payInFull("TC-001", BAD_CARD);
        assertNull(payment.getReceiptNo());
        assertFalse(tc1.isPaid());
    }

    @Test
    public void insurancePaysInFull()
    {
        agreeEstimate(tc2);
        InsuranceClaim claim = system.payByInsurance("TC-002", "POL-001");
        assertEquals("APPROVED_FULL", system.processInsuranceClaim(claim.getClaimId()));
        assertTrue(tc2.isPaid());
    }

    @Test
    public void insurancePaysPartAndClientPaysRest()
    {
        agreeEstimate(tc3);
        InsuranceClaim claim = system.payByInsurance("TC-003", "POL-003");
        assertEquals("APPROVED_PART", system.processInsuranceClaim(claim.getClaimId()));
        assertFalse(tc3.isPaid());
        Payment rest = system.payRemainingBalance(claim.getClaimId(), GOOD_CARD);
        assertEquals(680.0, rest.getAmount(), 0.001);
        assertTrue(tc3.isPaid());
    }

    @Test
    public void rejectedClaimClientPaysEverything()
    {
        agreeEstimate(tc6);
        InsuranceClaim claim = system.payByInsurance("TC-006", "POL-002");
        assertEquals("REJECTED", system.processInsuranceClaim(claim.getClaimId()));
        Payment rest = system.payRemainingBalance(claim.getClaimId(), GOOD_CARD);
        assertEquals(370.0, rest.getAmount(), 0.001);
        assertTrue(tc6.isPaid());
    }//33151070 Aadithya Sooraj

    @Test
    public void expiredPolicyGivesNoClaim()
    {
        agreeEstimate(tc4);
        assertFalse(system.verifyInsurancePolicy("POL-004"));
        assertNull(system.payByInsurance("TC-004", "POL-004"));
    }

    @Test
    public void cannotClaimOnSomeoneElsesPolicy()
    {
        agreeEstimate(tc1);
        assertNull(system.payByInsurance("TC-001", "POL-001"));
    }

    @Test
    public void noRemainingBalanceAfterFullApproval()
    {
        agreeEstimate(tc2);
        InsuranceClaim claim = system.payByInsurance("TC-002", "POL-001");
        system.processInsuranceClaim(claim.getClaimId());
        assertNull(system.payRemainingBalance(claim.getClaimId(), GOOD_CARD));
    }

    @Test
    public void registerPolicyOnlyForItsHolder()
    {
        assertNotNull(system.registerInsurancePolicy("C-002", "POL-001"));
        assertNull(system.registerInsurancePolicy("C-001", "POL-001"));
        assertNull(system.registerInsurancePolicy("C-004", "POL-004"));
    }
}
//33151070 Aadithya Sooraj