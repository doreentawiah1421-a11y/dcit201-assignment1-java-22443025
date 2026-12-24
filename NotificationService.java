import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class NotificationService {
    private final List<Notification> notifications = new ArrayList<>();

    public void add(Notification notification) {
        notifications.add(Objects.requireNonNull(notification, "notification"));
    }

    public double sendAll() {
        double totalCost = 0.0;
        for (Notification notification : notifications) {
            System.out.println(notification.send());
            if (notification.isValidRecipient()) {
                totalCost += notification.getCost();
            }
        }
        return totalCost;
    }

    public void scheduleAll(String dateTime) {
        for (Notification notification : notifications) {
            if (notification.isValidRecipient()
                    && notification instanceof Schedulable schedulable) {
                System.out.println(schedulable.schedule(dateTime));
            }
        }
    }
}
