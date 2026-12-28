package q4;

public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        String longMessage = "Dear student, the end of semester exams timetablle has been " 
        + "released. Please check the faculty notice board and the student portal for " + "your dates, times and venues. Report any clashes to the faculty office "
        + "before Friday. Good luck with your exams!";

        service.add(new SmsNotification("0234567890", "Lecture cancelled today."));
        service.add(new SmsNotification("0123456789", longMessage));
        service.add(new EmailNotification("ama@st.ug.edu.gh", "Your assignment is due on Friday."));
        service.add(new PushNotification("tok_1234567890", "Your results are now available."));
        service.add(new SmsNotification("12340", "This is an invalid recipient."));

        System.out.println("Sending all notifications...");
        double totalCost = service.sendAll();
        System.out.println("Total cost: GHS " + String.format("%.2f", totalCost));

        System.out.println("\nScheduling all notifications for 2027-01-15 9:00 AM...");
        service.scheduleAll("2027-01-15 9:00 AM");
    }
}
