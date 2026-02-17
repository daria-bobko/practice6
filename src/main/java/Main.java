public class Main {
    public static void main (String[] args){
        CheckoutService service = new CheckoutService();

        LoggingCheckoutService logger = new LoggingCheckoutService(service);

        String status = logger.checkout("HHFGW467");
        System.out.println(status);
    }
}
