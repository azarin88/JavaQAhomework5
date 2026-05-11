public class Main {
    public static void main(String[] args) {
        CreditPaymentService service = new CreditPaymentService();
        System.out.println("Ежемесячный платеж по кредиту со сроком на год составляет: "
                + service.calculate(12, 1000000, 9.99) + " руб.");
        System.out.println("Ежемесячный платеж по кредиту со сроком на два года составляет: "
                + service.calculate(24, 1000000, 9.99) + " руб.");
        System.out.println("Ежемесячный платеж по кредиту со сроком на три года составляет: "
                + service.calculate(36, 1000000,9.99) + " руб.");
    }
}
