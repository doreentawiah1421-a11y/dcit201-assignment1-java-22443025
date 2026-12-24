public class SmsNotification extends Notification implements Schedulable {
    private static final double COST_PER_SEGMENT = 0.05;
    private static final int CHARACTERS_PER_SEGMENT = 160;

    public SmsNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "SMS";
    }

    @Override
    public boolean isValidRecipient() {
        return getRecipient() != null && getRecipient().matches("0\\d{9}");
    }

    @Override
    public double getCost() {
        int segments = (getMessage().length() + CHARACTERS_PER_SEGMENT - 1)
                / CHARACTERS_PER_SEGMENT;
        return segments * COST_PER_SEGMENT;
    }

    @Override
    public String schedule(String dateTime) {
        return "Scheduled SMS to " + getRecipient() + " at " + dateTime;
    }
}
