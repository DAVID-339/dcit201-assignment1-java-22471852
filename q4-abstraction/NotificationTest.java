/*
 * Name: David Addo
 * Student ID: 22471852
 * Question: 4 - Abstraction
 */

public class NotificationTest {

    public static void main(String[] args) {

        NotificationService service = new NotificationService();

        SmsNotification sms = new SmsNotification(
            "0241234567",
            "Your registration has been confirmed."
        );

        EmailNotification email = new EmailNotification(
            "student@example.com",
            "Your examination timetable is available."
        );

        PushNotification push = new PushNotification(
            "tok_1234567890",
            "You have a new notification."
        );

        SmsNotification invalidSms = new SmsNotification(
            "12345",
            "This message has an invalid phone number."
        );

        String longMessage =
            "This is a long message for testing SMS charges. ".repeat(4);

        SmsNotification longSms = new SmsNotification(
            "0551234567",
            longMessage
        );

        service.add(sms);
        service.add(email);
        service.add(push);
        service.add(invalidSms);
        service.add(longSms);

        System.out.println("SENDING NOTIFICATIONS");
        System.out.println("---------------------");

        double totalCost = service.sendAll();

        System.out.println("\nTotal notification cost: GHS " +
                           String.format("%.2f", totalCost));

        System.out.println("\nSCHEDULED NOTIFICATIONS");
        System.out.println("-----------------------");

        service.scheduleAll("2026-12-28 09:00");
    }
}