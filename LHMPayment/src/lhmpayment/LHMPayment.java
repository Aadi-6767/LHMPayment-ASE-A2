//33151070 Aadithya Sooraj
package lhmpayment;

import java.time.LocalDate;

public class LHMPayment {

    public static void main(String[] args) {
        
        LHMPaymentSystem system = new LHMPaymentSystem();
        String goodCard = "1234567890123456";
        String badCard  = "1234";
        
        Client amira  = new Client("C-001", "Amira Hassan", "amira@email.com");
        Client ben    = new Client("C-002", "Ben Carter", "ben@email.com");
        Client chloe  = new Client("C-003", "Chloe Smith", "chloe@email.com");
        Client daniel = new Client("C-004", "Daniel Wong", "daniel@email.com");
        Client ella   = new Client("C-005", "Ella Morris", "ella@email.com");
        Client farid  = new Client("C-006", "Farid Khan", "farid@email.com");
        Client grace  = new Client("C-007", "Grace Lee", "grace@email.com");
        Client hassan = new Client("C-008", "Hassan Ali", "hassan@email.com");
        
        System.out.println("------- CLIENTS -------");
        
        Client[] clients = {amira, ben, chloe, daniel, ella, farid, grace, hassan};
        for(Client c : clients)
        {
            system.addClient(c);
            System.out.println(c.getClientId() + " | " + c.getName() + " | " + c.getEmail());
        }
        
        ContactPractitioner drPatel  = new ContactPractitioner("P-001", "Dr Patel");
        ContactPractitioner drRahman = new ContactPractitioner("P-002", "Dr Rahman");
        ContactPractitioner drChristy = new ContactPractitioner("P-003", "Dr Christy");
        
        System.out.println("\n------- PRACTITIONERS -------");
        
        System.out.println("Practitioner: " + drPatel.getPractitionerId() + " | " + drPatel.getName());
        System.out.println("Practitioner: " + drRahman.getPractitionerId() + " | " + drRahman.getName());
        System.out.println("Practitioner: " + drChristy.getPractitionerId() + " | " + drChristy.getName());
        
        Insurer meridian = new Insurer("INS-001", "Meridian Health");
        meridian.setSurcharge("Operation", 50);
        meridian.setSurcharge("Consultation", 10);

        Insurer aurora = new Insurer("INS-002", "Aurora Care");
        aurora.setSurcharge("Operation", 80);
        aurora.setSurcharge("Medicine", 5);
        
        System.out.println("\n------- INSURERS -------");
        
        Insurer[] insurers = { meridian, aurora };
        for (Insurer i : insurers) {
            system.addInsurer(i);
            System.out.println(i.getInsurerId() + " | " + i.getName() + " | Operation +" + i.getSurcharge("Operation") + " | Consultation +" + i.getSurcharge("Consultation") + " | Medicine +" + i.getSurcharge("Medicine"));
        }
        
        InsurancePolicy benPolicy    = new InsurancePolicy("POL-001", LocalDate.of(2027, 12, 31), 5000, meridian, ben);
        InsurancePolicy faridPolicy  = new InsurancePolicy("POL-002", LocalDate.of(2027, 12, 31), 0,    meridian, farid);
        InsurancePolicy chloePolicy  = new InsurancePolicy("POL-003", LocalDate.of(2027, 12, 31), 300,  aurora,   chloe);
        InsurancePolicy danielPolicy = new InsurancePolicy("POL-004", LocalDate.of(2025, 1, 31),  1000, aurora,   daniel);
        InsurancePolicy ellaPolicy   = new InsurancePolicy("POL-005", LocalDate.of(2027, 12, 31), 2000, aurora,   ella);
        
        System.out.println("\n------- POLICIES -------");
        
        InsurancePolicy[] policies = {benPolicy, faridPolicy, chloePolicy, danielPolicy, ellaPolicy};
        for (InsurancePolicy p : policies)
        {
            system.addPolicy(p);
            System.out.println(p.getPolicyNo() + " | " + p.getHolder().getName() + " | " + p.getInsurer().getName() + " | cover " + p.getCoverLimit() + " | expires " + p.getExpiryDate() + " | valid: " + p.isValid());
        }
        
        CostCalculator selfFunded   = new SelfFundedCost();
        CostCalculator meridianCost = new InsuredCost(meridian);
        CostCalculator auroraCost   = new InsuredCost(aurora);
        
        LocalDate today = LocalDate.now();
        
        TreatmentCourse tc1 = new TreatmentCourse("TC-001", amira, drPatel, today, false, 0);
        tc1.addItem(new Consultation("IT-001", 100, 0, selfFunded, "Check-up"));
        tc1.addItem(new Operation("IT-002", 400, 0, selfFunded, "Knee surgery"));
        
        TreatmentCourse tc2 = new TreatmentCourse("TC-002", ben, drPatel, today, false, 0);
        tc2.addItem(new Consultation("IT-003", 100, 0, meridianCost, "Check-up"));
        tc2.addItem(new Operation("IT-004", 400, 0, meridianCost, "Knee surgery"));
        
        TreatmentCourse tc3 = new TreatmentCourse("TC-003", chloe, drRahman, today, false, 0);
        tc3.addItem(new Operation("IT-005", 800, 0, auroraCost, "Shoulder surgery"));
        tc3.addItem(new Consultation("IT-006", 100, 0, auroraCost, "Follow-up"));
        
        TreatmentCourse tc4 = new TreatmentCourse("TC-004", daniel, drChristy, today, false, 0);
        tc4.addItem(new Consultation("IT-007", 100, 0, auroraCost, "Check-up"));
        tc4.addItem(new ClinicalReport("IT-008", 50, 0, auroraCost, "DOC-0041"));
        
        TreatmentCourse tc5 = new TreatmentCourse("TC-005", ella, drChristy, today, false, 0);
        tc5.addItem(new Operation("IT-009", 1200, 0, auroraCost, "Hip surgery"));
        Operation physio = new Operation("IT-010", 300, 0, auroraCost, "Physio session");
        tc5.addItem(physio);
        
        TreatmentCourse tc6 = new TreatmentCourse("TC-006", farid, drRahman, today, false, 0);
        tc6.addItem(new Operation("IT-011", 300, 0, meridianCost, "Minor surgery"));
        tc6.addItem(new Prescription("IT-012", 20, 0, meridianCost, true));
        
        TreatmentCourse tc7 = new TreatmentCourse("TC-007", grace, drPatel, today, true, 75);
        tc7.addItem(new Consultation("IT-013", 100, 0, selfFunded, "Follow-up"));
        
        TreatmentCourse tc8 = new TreatmentCourse("TC-008", hassan, drChristy, today, false, 0);
        tc8.addItem(new Operation("IT-014", 600, 150, selfFunded, "Cataract surgery"));
        tc8.addItem(new Medicine("IT-015", 2, 0, selfFunded, "Painkillers", 10));
        
        System.out.println("\n------- TREATMENT COURSES -------");
        
        TreatmentCourse[] courses = {tc1, tc2, tc3, tc4, tc5, tc6, tc7, tc8};
        for (TreatmentCourse tc : courses)
        {
            system.addCourse(tc);
            System.out.println(tc.getCourseId() + " | " + tc.getClient().getName() + " | " + tc.getPractitioner().getName() + " | items " + tc.getItems().size() + " | restarted: " + tc.isRestarted() + " | cost " + system.calculateTreatmentCost(tc.getCourseId()));
        }
        
        System.out.println("\n------- FIND COURSE -------");
        
        System.out.println("TC-001: " + (system.findTreatmentCourse("TC-001") != null ? "found" : "course not recognised"));
        System.out.println("TC-999: " + (system.findTreatmentCourse("TC-999") != null ? "found" : "course not recognised"));
        
        System.out.println("\n------- 1. AMIRA | SELF-FUNDED | PAY IN FULL -------");
        
        Estimate e1 = drPatel.prepareEstimate(tc1);
        system.acceptEstimate(e1.getEstimateId());
        Payment p1 = system.payInFull("TC-001", goodCard);
        System.out.println(e1.getEstimateId() + " | " + e1.getAmount() + " | " + e1.getStatus());
        System.out.println(p1.getPaymentId() + " | paid " + p1.getAmount() + " | receipt " + p1.getReceiptNo() + " | course paid: " + tc1.isPaid());
        
        System.out.println("\n------- 2. BEN | INSURED | APPROVED IN FULL -------");
        
        Estimate e2 = drPatel.prepareEstimate(tc2);
        system.acceptEstimate(e2.getEstimateId());
        InsuranceClaim c2 = system.payByInsurance("TC-002", "POL-001");
        String d2 = system.processInsuranceClaim(c2.getClaimId());
        System.out.println(e2.getEstimateId() + " | " + e2.getAmount() + " | " + e2.getStatus());
        System.out.println(c2.getClaimId() + " | claimed " + c2.getAmountClaimed() + " | approved " + c2.getAmountApproved() + " | " + d2 + " | course paid: " + tc2.isPaid());
        
        System.out.println("\n------- 3. CHLOE | INSURED | APPROVED IN PART -------");
        
        Estimate e3 = drRahman.prepareEstimate(tc3);
        system.acceptEstimate(e3.getEstimateId());
        InsuranceClaim c3 = system.payByInsurance("TC-003", "POL-003");
        String d3 = system.processInsuranceClaim(c3.getClaimId());
        Payment p3 = system.payRemainingBalance(c3.getClaimId(), goodCard);
        System.out.println(e3.getEstimateId() + " | " + e3.getAmount() + " | " + e3.getStatus());
        System.out.println(c3.getClaimId() + " | claimed " + c3.getAmountClaimed() + " | approved " + c3.getAmountApproved() + " | " + d3 + " | remaining " + c3.getRemainingBalance());
        System.out.println(p3.getPaymentId() + " | paid " + p3.getAmount() + " | receipt " + p3.getReceiptNo() + " | course paid: " + tc3.isPaid());
        
        System.out.println("\n------- 4. DANIEL | POLICY EXPIRED | PAY IN FULL INSTEAD -------");
        
        Estimate e4 = drChristy.prepareEstimate(tc4);
        system.acceptEstimate(e4.getEstimateId());
        InsuranceClaim c4 = system.payByInsurance("TC-004", "POL-004");
        Payment p4 = system.payInFull("TC-004", goodCard);
        System.out.println("POL-004 valid: " + system.verifyInsurancePolicy("POL-004") + " | claim created: " + (c4 != null));
        System.out.println(p4.getPaymentId() + " | paid " + p4.getAmount() + " | receipt " + p4.getReceiptNo() + " | course paid: " + tc4.isPaid());
        
        System.out.println("\n------- 5. ELLA | ESTIMATE REJECTED AND REVISED -------");
        
        Estimate e5 = drChristy.prepareEstimate(tc5);
        system.rejectEstimate(e5.getEstimateId());
        tc5.getItems().remove(physio);
        Estimate e5b = system.reviseEstimate("TC-005");
        system.acceptEstimate(e5b.getEstimateId());
        InsuranceClaim c5 = system.payByInsurance("TC-005", "POL-005");
        String d5 = system.processInsuranceClaim(c5.getClaimId());
        System.out.println(e5.getEstimateId() + " | " + e5.getAmount() + " | " + e5.getStatus());
        System.out.println(e5b.getEstimateId() + " | " + e5b.getAmount() + " | " + e5b.getStatus());
        System.out.println(c5.getClaimId() + " | claimed " + c5.getAmountClaimed() + " | approved " + c5.getAmountApproved() + " | " + d5 + " | course paid: " + tc5.isPaid());
        
        System.out.println("\n------- 6. FARID | CLAIM REJECTED | PAYS FULL BALANCE -------");
        
        Estimate e6 = drRahman.prepareEstimate(tc6);
        system.acceptEstimate(e6.getEstimateId());
        InsuranceClaim c6 = system.payByInsurance("TC-006", "POL-002");
        String d6 = system.processInsuranceClaim(c6.getClaimId());
        Payment p6 = system.payRemainingBalance(c6.getClaimId(), goodCard);
        System.out.println(c6.getClaimId() + " | claimed " + c6.getAmountClaimed() + " | approved " + c6.getAmountApproved() + " | " + d6 + " | remaining " + c6.getRemainingBalance());
        System.out.println(p6.getPaymentId() + " | paid " + p6.getAmount() + " | receipt " + p6.getReceiptNo() + " | course paid: " + tc6.isPaid());
        
        System.out.println("\n------- 7. GRACE | RESTART FEE | FIRST CARD FAILS -------");
        
        Estimate e7 = drPatel.prepareEstimate(tc7);
        system.acceptEstimate(e7.getEstimateId());
        Payment p7a = system.payInFull("TC-007", badCard);
        System.out.println(p7a.getPaymentId() + " | bad card | receipt " + p7a.getReceiptNo() + " | course paid: " + tc7.isPaid());
        Payment p7b = system.payInFull("TC-007", goodCard);
        System.out.println(p7b.getPaymentId() + " | paid " + p7b.getAmount() + " | receipt " + p7b.getReceiptNo() + " | course paid: " + tc7.isPaid());
        
        System.out.println("\n------- 8. HASSAN | EXTERNAL PROVIDER CHARGE -------");
        
        Estimate e8 = drChristy.prepareEstimate(tc8);
        system.acceptEstimate(e8.getEstimateId());
        Payment p8 = system.payInFull("TC-008", goodCard);
        System.out.println(e8.getEstimateId() + " | " + e8.getAmount() + " | " + e8.getStatus());
        System.out.println(p8.getPaymentId() + " | paid " + p8.getAmount() + " | receipt " + p8.getReceiptNo() + " | course paid: " + tc8.isPaid());
        
        System.out.println("\n------- REGISTER POLICY -------");
        
        System.out.println("POL-001 for Ben (C-002): " + (system.registerInsurancePolicy("C-002", "POL-001") != null));
        System.out.println("POL-001 for Amira (C-001): " + (system.registerInsurancePolicy("C-001", "POL-001") != null));
        
        System.out.println("\n------- OCL CHECKS -------");
        
        for (TreatmentCourse tc : courses)
        {
            System.out.println(tc.getCourseId() + " | inv atLeastOneItem: " + OCL.courseHasItems(tc) + " | inv oneAcceptedEstimate: " + OCL.atMostOneAcceptedEstimate(tc) + " | post calculateCost: " + OCL.calculateCostPost(tc, tc.calculateCost()));
        }
        
        System.out.println("inv validStatus (" + e5.getEstimateId() + "): " + OCL.estimateStatusValid(e5));
        
        for (InsurancePolicy p : policies)
        {
            System.out.println(p.getPolicyNo() + " | inv nonNegativeCover: " + OCL.coverNotNegative(p));
        }
        
        InsuranceClaim[] allClaims = {c2, c3, c5, c6};
        for (InsuranceClaim c : allClaims)
        {
        System.out.println(c.getClaimId() + " | inv approvedWithinClaimed: " + OCL.approvedWithinClaimed(c) + " | inv claimOnOwnPolicy: " + OCL.claimOnOwnPolicy(c) + " | post assessClaim: " + OCL.assessClaimPost(c, c.getDecision()));
        }
        
        System.out.println("TC-001 | post payInFull: " + OCL.payInFullPost(tc1, p1));
        System.out.println("TC-001 | pre payInFull now (already paid): " + OCL.payInFullPre(tc1));
    }
}
//33151070 Aadithya Sooraj