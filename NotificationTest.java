public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();
        String longMessage = "This is a long SMS message used to demonstrate "
                + "the per-segment charge. It contains more than one hundred "
                + "and sixty characters, so the notification costs GHS 0.10 "
                + "to send to a valid mobile number.";

        service.add(new SmsNotification("0241234567", "Your order is ready."));
        service.add(new EmailNotification("student@example.edu",
                "Your assignment feedback is available."));
        service.add(new PushNotification("tok_1234567890",
                "A new campus announcement is available."));
        service.add(new SmsNotification("12345",
                "This recipient number is invalid."));
        service.add(new SmsNotification("0559876543", longMessage));

        double totalCost = service.sendAll();
        System.out.printf("Total cost of valid notifications: GHS %.2f%n",
                totalCost);
        service.scheduleAll("2026-12-25 09:00");
    }
}
