public class Q5_loan_approval {
    public static void main(String[] args) {

        int creditScore = 780;
        double income = 900000;
        double debtRatio = 32;

        String decision;
        if (creditScore < 600) {
            decision = "Rejected";
        }
        else if (creditScore >= 750 && debtRatio <= 40) {
            decision = "Approved (Prime 9.0%)";
        }
        else if (creditScore >= 600 && creditScore <= 749
                && debtRatio <= 35 && income >= 400000) {
            decision = "Approved (Standard 11.5%)";
        }
        else {
            decision = "Manual Review";
        }

        System.out.println("Loan Decision: " + decision);
    }
}
