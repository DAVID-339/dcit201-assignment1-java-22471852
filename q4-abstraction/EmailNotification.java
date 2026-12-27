/*
 * Name: David Addo
 * Student ID: 22471852
 * Question: 4 - Abstraction
 */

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
        int atPosition = getRecipient().indexOf("@");
        int dotPosition = getRecipient().indexOf(".", atPosition + 1);

        return atPosition >= 0 && dotPosition > atPosition;
    }

    @Override
    public double getCost() {
        return 0.0;
    }

    @Override
    public String schedule(String dateTime) {
        return "Email scheduled for " + dateTime +
               " to " + getRecipient();
    }
}