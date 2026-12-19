//33151070 Aadithya Sooraj
package lhmpayment;

public class OCL {

    public static boolean courseHasItems(TreatmentCourse course)
    {
        return course.getItems().size() >= 1;
    }

    public static boolean atMostOneAcceptedEstimate(TreatmentCourse course)
    {
        int accepted = 0;
        for (Estimate estimate : course.getEstimates())
        {
            if (estimate.getStatus().equals("ACCEPTED"))
            {
                accepted++;
            }
        }
        return accepted <= 1;
    }//33151070 Aadithya Sooraj

    public static boolean calculateCostPost(TreatmentCourse course, double result)
    {
        double sum = 0;
        for (TreatmentItem item : course.getItems())
        {
            sum = sum + item.getCost();
        }
        if (course.isRestarted())
        {
            sum = sum + course.getRestartFee();
        }
        return Math.abs(result - sum) < 0.001;
    }//33151070 Aadithya Sooraj

    public static boolean estimateStatusValid(Estimate estimate)
    {
        String s = estimate.getStatus();
        return s.equals("PENDING") || s.equals("ACCEPTED") || s.equals("REJECTED");
    }//33151070 Aadithya Sooraj

    public static boolean coverNotNegative(InsurancePolicy policy)
    {
        return policy.getCoverLimit() >= 0;
    }//33151070 Aadithya Sooraj

    public static boolean approvedWithinClaimed(InsuranceClaim claim)
    {
        return claim.getAmountApproved() >= 0 && claim.getAmountApproved() <= claim.getAmountClaimed();
    }//33151070 Aadithya Sooraj

    public static boolean claimOnOwnPolicy(InsuranceClaim claim)
    {
        return claim.getPolicy().getHolder() == claim.getCourse().getClient();
    }//33151070 Aadithya Sooraj

    public static boolean assessClaimPost(InsuranceClaim claim, String result)
    {
        boolean validDecision = result.equals("APPROVED_FULL") || result.equals("APPROVED_PART")
                || result.equals("REJECTED");
        return validDecision && approvedWithinClaimed(claim);
    }//33151070 Aadithya Sooraj

    public static boolean payInFullPre(TreatmentCourse course)
    {
        boolean hasAccepted = false;
        for (Estimate estimate : course.getEstimates())
        {
            if (estimate.getStatus().equals("ACCEPTED"))
            {
                hasAccepted = true;
            }
        }
        return hasAccepted && !course.isPaid();
    }

    public static boolean payInFullPost(TreatmentCourse course, Payment result)
    {
        return result instanceof CardPayment && course.isPaid() && result.getReceiptNo() != null;
    }
}
//33151070 Aadithya Sooraj