//33151070 Aadithya Sooraj
package lhmpayment;

public class ContactPractitioner {
    
    private String practitionerId;
    private String name;
    
    public ContactPractitioner(String practitionerId, String name) 
    {
        this.practitionerId = practitionerId;
        this.name = name;
    }
    
    public String getPractitionerId()
    {
        return practitionerId;
    }
    
    public String getName()
    {
        return name;
    }
    
    public Estimate prepareEstimate(TreatmentCourse course)
    {
        double amount = course.calculateCost();

        String estimateId = "EST-" + course.getCourseId() + "-" + (course.getEstimates().size() + 1);

        Estimate estimate = new Estimate(estimateId, amount);

        course.addEstimate(estimate);

        return estimate;
    }
}
//33151070 Aadithya Sooraj