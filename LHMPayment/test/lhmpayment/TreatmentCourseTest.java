//33151070 Aadithya Sooraj
package lhmpayment;

import java.time.LocalDate;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class TreatmentCourseTest {

    private Client amira;
    private ContactPractitioner drPatel;
    private CostCalculator selfFunded;
    private TreatmentCourse course;

    @Before
    public void setUp()
    {
        amira = new Client("C-001", "Amira Hassan", "amira@email.com");
        drPatel = new ContactPractitioner("P-001", "Dr Patel");
        selfFunded = new SelfFundedCost();
        course = new TreatmentCourse("TC-001", amira, drPatel, LocalDate.now(), false, 0);
        course.addItem(new Consultation("IT-001", 100, 0, selfFunded, "Check-up"));
        course.addItem(new Operation("IT-002", 400, 0, selfFunded, "Knee surgery"));
    }

    @Test
    public void costIsSumOfItems()
    {
        assertEquals(500.0, course.calculateCost(), 0.001);
    }

    @Test
    public void restartFeeAddedOnlyWhenRestarted()
    {
        TreatmentCourse restarted = new TreatmentCourse("TC-007", amira, drPatel, LocalDate.now(), true, 75);
        restarted.addItem(new Consultation("IT-003", 100, 0, selfFunded, "Follow-up"));
        assertEquals(175.0, restarted.calculateCost(), 0.001);

        TreatmentCourse notRestarted = new TreatmentCourse("TC-009", amira, drPatel, LocalDate.now(), false, 75);
        notRestarted.addItem(new Consultation("IT-004", 100, 0, selfFunded, "Follow-up"));
        assertEquals(100.0, notRestarted.calculateCost(), 0.001);
    }

    @Test
    public void newCourseIsNotPaidUntilMarked()
    {
        assertFalse(course.isPaid());
        course.markAsPaid();
        assertTrue(course.isPaid());
    }

    @Test
    public void navigationToClientAndPractitioner()
    {
        assertEquals("Amira Hassan", course.getClient().getName());
        assertEquals("Dr Patel", course.getPractitioner().getName());
    }

    @Test
    public void practitionerPreparesEstimateForCourseCost()
    {
        Estimate estimate = drPatel.prepareEstimate(course);
        assertEquals("EST-TC-001-1", estimate.getEstimateId());
        assertEquals(500.0, estimate.getAmount(), 0.001);
        assertEquals("PENDING", estimate.getStatus());
        assertEquals(1, course.getEstimates().size());
    }

    @Test
    public void revisedEstimateGetsNextNumber()
    {
        drPatel.prepareEstimate(course);
        Estimate revised = drPatel.prepareEstimate(course);
        assertEquals("EST-TC-001-2", revised.getEstimateId());
        assertEquals(2, course.getEstimates().size());
    }
}
//33151070 Aadithya Sooraj