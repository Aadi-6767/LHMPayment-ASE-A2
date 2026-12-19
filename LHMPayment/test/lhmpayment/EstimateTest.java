//33151070 Aadithya Sooraj
package lhmpayment;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class EstimateTest {

    private Estimate estimate;

    @Before
    public void setUp()
    {
        estimate = new Estimate("EST-TC-001-1", 500);
    }

    @Test
    public void newEstimateIsPending()
    {
        assertEquals("PENDING", estimate.getStatus());
    }

    @Test
    public void acceptChangesPendingToAccepted()
    {
        estimate.accept();
        assertEquals("ACCEPTED", estimate.getStatus());
    }

    @Test
    public void rejectChangesPendingToRejected()
    {
        estimate.reject();
        assertEquals("REJECTED", estimate.getStatus());
    }

    @Test
    public void acceptedEstimateCannotBeRejected()
    {
        estimate.accept();
        estimate.reject();
        assertEquals("ACCEPTED", estimate.getStatus());
    }

    @Test
    public void rejectedEstimateCannotBeAccepted()
    {
        estimate.reject();
        estimate.accept();
        assertEquals("REJECTED", estimate.getStatus());
    }
}
//33151070 Aadithya Sooraj