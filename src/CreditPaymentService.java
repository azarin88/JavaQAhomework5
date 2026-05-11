public class CreditPaymentService {
    public int calculate(int NumberOfPayments, int InitialLoanAmount) {
        return (int) ((InitialLoanAmount * (9.99 / (100 * 12)) *
                Math.pow(1 + (9.99 / (100 * 12)), NumberOfPayments)) /
                ((Math.pow(1 + (9.99 / (100 * 12)), NumberOfPayments)) - 1));
    }
}