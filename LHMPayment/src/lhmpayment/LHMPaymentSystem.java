//33151070 Aadithya Sooraj
package lhmpayment;

import java.util.ArrayList;

public class LHMPaymentSystem implements PaymentSystemInterface {
    
    private ArrayList<Client> clients;
    private ArrayList<TreatmentCourse> courses;
    private ArrayList<Insurer> insurers;
    private ArrayList<InsurancePolicy> policies;
    private ArrayList<InsuranceClaim> claims;
    private ArrayList<Payment> payments;
    
    public LHMPaymentSystem()
    {
        this.clients = new ArrayList<>();
        this.courses = new ArrayList<>();
        this.insurers = new ArrayList<>();
        this.policies = new ArrayList<>();
        this.claims = new ArrayList<>();
        this.payments = new ArrayList<>();
    }
    
    public void addClient(Client client)
    {
        clients.add(client);
    }

    public void addCourse(TreatmentCourse course)
    {
        courses.add(course);
    }

    public void addInsurer(Insurer insurer)
    {
        insurers.add(insurer);
    }

    public void addPolicy(InsurancePolicy policy)
    {
        policies.add(policy);
    }
    
    private Client findClient(String clientId)
    {
        for (Client client : clients)
        {
            if (client.getClientId().equals(clientId))
            {
                return client;
            }
        }
        return null;
    }
    
    private InsurancePolicy findPolicy(String policyNo)
    {
        for (InsurancePolicy policy : policies)
        {
            if (policy.getPolicyNo().equals(policyNo))
            {
                return policy;
            }
        }
        return null;
    }
    
    private InsuranceClaim findClaim(String claimId)
    {
        for (InsuranceClaim claim : claims)
        {
            if (claim.getClaimId().equals(claimId))
            {
                return claim;
            }
        }
        return null;
    }
    
    private Estimate findEstimate(String estimateId)
    {
        for (TreatmentCourse course : courses)
        {
            for (Estimate estimate : course.getEstimates())
            {
                if (estimate.getEstimateId().equals(estimateId))
                {
                    return estimate;
                }
            }
        }
        return null;
    }
    
    private Estimate findAcceptedEstimate(TreatmentCourse course)
    {
        for (Estimate estimate : course.getEstimates())
        {
            if (estimate.getStatus().equals("ACCEPTED"))
            {
                return estimate;
            }
        }
        return null;
    }
    
    private String nextPaymentId()
    {
        return "PAY-" + (payments.size() + 1);
    }

    private String nextClaimId()
    {
        return "CLAIM-" + (claims.size() + 1);
    }
    
    @Override
    public TreatmentCourse findTreatmentCourse(String courseId)
    {
        for (TreatmentCourse course : courses)
        {
            if (course.getCourseId().equals(courseId))
            {
                return course;
            }
        }
        return null;
    }
    
    @Override
    public double calculateTreatmentCost(String courseId)
    {
        TreatmentCourse course = findTreatmentCourse(courseId);
        if (course == null)
        {
            return 0;
        }
        return course.calculateCost();
    }// 33151070 Aadithya Sooraj
    
    @Override
    public void acceptEstimate(String estimateId)
    {
        Estimate estimate = findEstimate(estimateId);
        if (estimate != null)
        {
            estimate.accept();
        }
    }
    
    @Override
    public void rejectEstimate(String estimateId)
    {
        Estimate estimate = findEstimate(estimateId);
        if (estimate != null)
        {
            estimate.reject();
        }
    }
    
    @Override
    public Estimate reviseEstimate(String courseId)
    {
        TreatmentCourse course = findTreatmentCourse(courseId);
        if (course == null)
        {
            return null;
        }
        return course.getPractitioner().prepareEstimate(course);
    }
    
    @Override
    public boolean verifyInsurancePolicy(String policyNo)
    {
        InsurancePolicy policy = findPolicy(policyNo);
        return policy != null && policy.isValid();
    } //33151070 Aadithya Sooraj
    
    @Override
    public Payment payInFull(String courseId, String cardNo)
    {
        TreatmentCourse course = findTreatmentCourse(courseId);
        if (course == null)
        {
            return null;
        }
        Estimate agreed = findAcceptedEstimate(course);
        if (agreed == null || course.isPaid())
        {
            return null;
        }

        CardPayment payment = new CardPayment(nextPaymentId(), agreed.getAmount(), course, cardNo);
        payments.add(payment);
        if (payment.process())
        {
            course.markAsPaid();
        }
        return payment;
    } //33151070 Aadithya Sooraj
    
    @Override
    public InsuranceClaim payByInsurance(String courseId, String policyNo)
    {
        TreatmentCourse course = findTreatmentCourse(courseId);
        if (course == null || course.isPaid() || findAcceptedEstimate(course) == null)
        {
            return null;
        }
        if (!verifyInsurancePolicy(policyNo))
        {
            return null;
        }

        InsurancePolicy policy = findPolicy(policyNo);
        if (policy.getHolder() != course.getClient())
        {
         return null;
        }
        InsuranceClaim claim = new InsuranceClaim(nextClaimId(), policy, course);
        claims.add(claim);
        return claim;
    }//33151070 Aadithya Sooraj
    
    @Override
    public String processInsuranceClaim(String claimId)
    {
        InsuranceClaim claim = findClaim(claimId);
        if (claim == null)
        {
            return null;
        }

        String decision = claim.getPolicy().getInsurer().assessClaim(claim);

        InsurerPayment insurerPayment = new InsurerPayment(nextPaymentId(), claim.getCourse(), claim);
        payments.add(insurerPayment);
        insurerPayment.process();

        if (decision.equals("APPROVED_FULL"))
        {
            claim.getCourse().markAsPaid();
        }
        return decision;
    } //33151070 Aadithya Sooraj
    
    @Override
    public Payment payRemainingBalance(String claimId, String cardNo)
    {
        InsuranceClaim claim = findClaim(claimId);
        if (claim == null || claim.getCourse().isPaid())
        {
            return null;
        }
        if (claim.getDecision().equals("PENDING") || claim.getDecision().equals("APPROVED_FULL"))
        {
            return null;
        }

        CardPayment payment = new CardPayment(nextPaymentId(), claim.getRemainingBalance(),claim.getCourse(), cardNo);
        payments.add(payment);
        if (payment.process())
        {
            claim.getCourse().markAsPaid();
        }
        return payment;
    } //33151070 Aadithya Sooraj
    
    @Override
    public InsurancePolicy registerInsurancePolicy(String clientId, String policyNo)
    {
        Client client = findClient(clientId);
        InsurancePolicy policy = findPolicy(policyNo);
        if (client == null || policy == null)
        {
            return null;
        }
        if (policy.getHolder() != client || !verifyInsurancePolicy(policyNo))
        {
            return null;
        }
        return policy;
    }
}
//33151070 Aadithya Sooraj