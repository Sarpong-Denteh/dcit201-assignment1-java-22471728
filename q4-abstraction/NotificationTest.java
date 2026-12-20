// Name: SARPONG DENTEH | Student ID: 22471728 | Question: 4
public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();
        String longMessage = "This SMS has more than 160 characters. ".repeat(5);

        service.add(new SmsNotification("0241234567", "Your class starts at 10."));
        service.add(new EmailNotification("student@ug.edu.gh", "Your assignment is due soon."));
        service.add(new PushNotification("tok_12345678", "A new notice is available."));
        service.add(new SmsNotification("12345", "This recipient is invalid."));
        service.add(new EmailNotification("student.example.com", "This email is invalid."));
        service.add(new PushNotification("bad_token", "This device token is invalid."));
        service.add(new SmsNotification("0207654321", longMessage));

        double totalCost = service.sendAll();
        System.out.printf("Total valid notification cost: GHS %.2f%n", totalCost);
        service.scheduleAll("2026-12-21 09:00");
    }
}
