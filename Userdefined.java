public class Userdefined {

    // Interface
    interface InterestRate {
        double calculateInterest(double amount);
    }

    // Savings Account
    static class SavingsAccount implements InterestRate {
        public double calculateInterest(double amount) {
            return amount * 0.04;
        }
    }

    // Current Account
    static class CurrentAccount implements InterestRate {
        public double calculateInterest(double amount) {
            return amount * 0.03;
        }
    }

    // Loan Account
    static class LoanAccount implements InterestRate {
        public double calculateInterest(double amount) {
            return amount * 0.06;
        }
    }

    // MAIN METHOD (compiler WILL find this)
    public static void main(String[] args) {

        InterestRate savings = new SavingsAccount();
        InterestRate current = new CurrentAccount();
        InterestRate loan = new LoanAccount();

        double amount = 10000;

        System.out.println("Savings Account Monthly Interest: ₹" +
                savings.calculateInterest(amount));

        System.out.println("Current Account Monthly Interest: ₹" +
                current.calculateInterest(amount));

        System.out.println("Loan Account Monthly Interest: ₹" +
                loan.calculateInterest(amount));
    }
}