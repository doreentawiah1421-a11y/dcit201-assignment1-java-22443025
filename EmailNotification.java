public class EmailNotification extends Notification implements Schedulable {
    public EmailNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "Email";
    }

    @Override
    public boolean isValidRecipient() {
        if (getRecipient() == null) {
            return false;
        }
        int atIndex = getRecipient().indexOf('@');
        return atIndex >= 0 && getRecipient().indexOf('.', atIndex + 1) >= 0;
    }

    @Override
    public double getCost() {
        return 0.0;
    }

    @Override
    public String schedule(String dateTime) {
        return "Scheduled email to " + getRecipient() + " at " + dateTime;
    }
}
