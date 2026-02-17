public class GodShopService {
    // TODO: split responsibilities into separate services.
    public void registerUser(String email) {}
    // реєстрація користувача


    public void addProduct(String name, double price) {}
    public void createOrder(String userEmail, String productName) {}
    public void payOrder(long orderId) {}
    // процес замовлення


    public void sendEmail(String email, String message) {}
    // зв'язок з користувачем


    public void exportReport(String fromDate, String toDate) {}
    // формування звіту

}
