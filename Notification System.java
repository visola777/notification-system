abstract class Notification {
abstract void send();
}

class Email extends Notification {
    void send() { System.out.println("email sent"); }
}
 class SMS extends Notification(
void send() { System.out.println("Sms sent"); }
}

public class NotifyApp {
    public static void main(String[] args) {
       Notification m = new SMS();
       n.send();
  }
}