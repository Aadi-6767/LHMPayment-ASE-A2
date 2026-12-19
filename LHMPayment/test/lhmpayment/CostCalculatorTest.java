//33151070 Aadithya Sooraj
package lhmpayment;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class CostCalculatorTest {

    private Insurer meridian;
    private CostCalculator selfFunded;
    private CostCalculator insured;

    @Before
    public void setUp()
    {
        meridian = new Insurer("INS-001", "Meridian Health");
        meridian.setSurcharge("Operation", 50);
        meridian.setSurcharge("Consultation", 10);
        selfFunded = new SelfFundedCost();
        insured = new InsuredCost(meridian);
    }

    @Test
    public void selfFundedReturnsAmountUnchanged()
    {
        assertEquals(400.0, selfFunded.calculateCost(400, "Operation"), 0.001);
    }

    @Test
    public void insuredAddsSurchargeForItemType()
    {
        assertEquals(450.0, insured.calculateCost(400, "Operation"), 0.001);
        assertEquals(110.0, insured.calculateCost(100, "Consultation"), 0.001);
    }

    @Test
    public void insuredAddsNothingWhenNoSurchargeSet()
    {
        assertEquals(20.0, insured.calculateCost(20, "Prescription"), 0.001);
    }

    @Test
    public void sameItemDifferentCalculatorGivesDifferentPrice()
    {
        Operation op = new Operation("IT-001", 400, 0, selfFunded, "Knee surgery");
        assertEquals(400.0, op.getCost(), 0.001);
        op.setCostCalculator(insured);
        assertEquals(450.0, op.getCost(), 0.001);
    }//33151070 Aadithya Sooraj

    @Test
    public void eachItemReportsItsOwnType()
    {
        assertEquals("Operation", new Operation("I1", 1, 0, selfFunded, "x").getItemType());
        assertEquals("Consultation", new Consultation("I2", 1, 0, selfFunded, "x").getItemType());
        assertEquals("Medicine", new Medicine("I3", 1, 0, selfFunded, "x", 1).getItemType());
        assertEquals("ClinicalReport", new ClinicalReport("I4", 1, 0, selfFunded, "x").getItemType());
        assertEquals("Prescription", new Prescription("I5", 1, 0, selfFunded, false).getItemType());
    }

    @Test
    public void medicineMultipliesByQuantity()
    {
        Medicine painkillers = new Medicine("IT-002", 2, 0, selfFunded, "Painkillers", 10);
        assertEquals(20.0, painkillers.getCost(), 0.001);
    }//33151070 Aadithya Sooraj

    @Test
    public void externalProviderChargeIsAdded()
    {
        Operation op = new Operation("IT-003", 600, 150, selfFunded, "Cataract surgery");
        assertEquals(750.0, op.getCost(), 0.001);
    }
}
//33151070 Aadithya Sooraj