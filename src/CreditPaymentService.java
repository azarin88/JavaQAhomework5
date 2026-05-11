public class CreditPaymentService {
    public int calculate(int numberOfPayments, int initialLoanAmount) {
        return (int) ((initialLoanAmount * (9.99 / (100 * 12)) *
                Math.pow(1 + (9.99 / (100 * 12)), numberOfPayments)) /
                ((Math.pow(1 + (9.99 / (100 * 12)), numberOfPayments)) - 1));
    }
}