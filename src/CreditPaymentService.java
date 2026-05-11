public class CreditPaymentService {
    public int calculate(int numberOfPayments, int initialLoanAmount, double annualInterestRate) {
        double k = Math.pow(1 + annualInterestRate / (100 * 12), numberOfPayments);
        return (int) (initialLoanAmount * (annualInterestRate / (100 * 12)) * k/(k  - 1));
    }
}