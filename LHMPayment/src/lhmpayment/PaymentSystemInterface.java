//33151070 Aadithya Sooraj
package lhmpayment;

public interface PaymentSystemInterface {
    
    TreatmentCourse findTreatmentCourse(String courseId);
    double calculateTreatmentCost(String courseId);
    void acceptEstimate(String estimateId);
    void rejectEstimate(String estimateId);
    Estimate reviseEstimate(String courseId);
    Payment payInFull(String courseId, String cardNo);
    InsuranceClaim payByInsurance(String courseId, String policyNo);
    boolean verifyInsurancePolicy(String policyNo);
    String processInsuranceClaim(String claimId);
    Payment payRemainingBalance(String claimId, String cardNo);
    InsurancePolicy registerInsurancePolicy(String clientId, String policyNo);
}
//33151070 Aadithya Sooraj