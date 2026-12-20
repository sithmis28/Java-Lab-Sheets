package q2;

public class notificationApp {
    public static void main(String[] args) {
        //create a notification reference variable
        //(an object to call notification class)
        notification n;

        //n referrs to an emailNotification class-> call send
        n = new emailNotification();
        n.send();

        //n referrs to an smsNotification class-> call send
        n = new smsNotification();
        n.send();
    }
}
