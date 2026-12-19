//33151070 Aadithya Sooraj
package lhmpayment;

import java.time.LocalDate;
import java.util.ArrayList;

public class TreatmentCourse {
    
    private String courseId;
    private double restartFee;
    private LocalDate startDate;
    private boolean isRestarted;
    private boolean isPaid;
    private Client client;
    private ContactPractitioner practitioner;
    private ArrayList<TreatmentItem> items;
    private ArrayList<Estimate> estimates;
 
    public TreatmentCourse(String courseId, Client client, ContactPractitioner practitioner, LocalDate startDate, boolean isRestarted, double restartFee)
    {
        this.courseId = courseId;
        this.client = client;
        this.practitioner = practitioner;
        this.startDate = startDate;
        this.isRestarted = isRestarted;
        this.restartFee = restartFee;
        this.isPaid = false;
        this.items = new ArrayList<TreatmentItem>();
        this.estimates = new ArrayList<Estimate>();
    }
    
    public void addItem(TreatmentItem item)
    {
        items.add(item);
    }
    
    public void addEstimate(Estimate estimate)
    {
        estimates.add(estimate);
    }
    
    public double calculateCost()
    {
        double total = 0;
        for (TreatmentItem item : items)
        {
            total = total + item.getCost();
        }
        if (isRestarted)
        {
            total = total + restartFee;
        }
        return total;
    }//33151070 Aadithya Sooraj
    
    public void markAsPaid()
    {
        this.isPaid = true;
    }
    
    public String getCourseId()
    {
        return courseId;
    }

    public Client getClient()
    {
        return client;
    }

    public ContactPractitioner getPractitioner()
    {
        return practitioner;
    }

    public LocalDate getStartDate()
    {
        return startDate;
    }

    public boolean isRestarted()
    {
        return isRestarted;
    }

    public double getRestartFee()
    {
        return restartFee;
    }

    public boolean isPaid()
    {
        return isPaid;
    }

    public ArrayList<TreatmentItem> getItems()
    {
        return items;
    }

    public ArrayList<Estimate> getEstimates()
    {
        return estimates;
    }   
}
//33151070 Aadithya Sooraj