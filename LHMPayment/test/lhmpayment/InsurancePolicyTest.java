//33151070 Aadithya Sooraj
package lhmpayment;

import java.time.LocalDate;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class InsurancePolicyTest {

    private Insurer aurora;
    private Client chloe;

    @Before
    public void setUp()
    {
        aurora = new Insurer("INS-002", "Aurora Care");
        chloe = new Client("C-003", "Chloe Smith", "chloe@email.com");
    }

    @Test
    public void policyExpiringNextYearIsValid()
    {
        InsurancePolicy p = new InsurancePolicy("POL-003", LocalDate.now().plusYears(1), 300, aurora, chloe);
        assertTrue(p.isValid());
    }

    @Test
    public void policyExpiredYesterdayIsNotValid()
    {
        InsurancePolicy p = new InsurancePolicy("POL-004", LocalDate.now().minusDays(1), 1000, aurora, chloe);
        assertFalse(p.isValid());
    }

    @Test
    public void policyExpiringTodayIsStillValid()
    {
        InsurancePolicy p = new InsurancePolicy("POL-006", LocalDate.now(), 500, aurora, chloe);
        assertTrue(p.isValid());
    }//33151070 Aadithya Sooraj

    @Test
    public void navigationToHolderAndInsurer()
    {
        InsurancePolicy p = new InsurancePolicy("POL-003", LocalDate.now().plusYears(1), 300, aurora, chloe);
        assertEquals("Chloe Smith", p.getHolder().getName());
        assertEquals("Aurora Care", p.getInsurer().getName());
    }
}
//33151070 Aadithya Sooraj