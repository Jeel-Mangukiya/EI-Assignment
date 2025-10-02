interface Notifier { void send(String msg); }
class EmailNotifier implements Notifier {
    public void send(String msg){ System.out.println("Email: " + msg); }
}
abstract class NotifierDecorator implements Notifier {
    protected Notifier wrappee;
    public NotifierDecorator(Notifier n){ this.wrappee = n; }
    public void send(String msg){ wrappee.send(msg); }
}
class SMSDecorator extends NotifierDecorator {
    public SMSDecorator(Notifier n){ super(n); }
    public void send(String msg){
        super.send(msg);
        System.out.println("SMS: " + msg);
    }
}
class PushDecorator extends NotifierDecorator {
    public PushDecorator(Notifier n){ super(n); }
    public void send(String msg){
        super.send(msg);
        System.out.println("Push: " + msg);
    }
}
class DecoratorExample {
    public static void main(String[] args){
        Notifier base = new EmailNotifier();
        Notifier withSMS = new SMSDecorator(base);
        Notifier withPush = new PushDecorator(withSMS);
        withPush.send("Meeting starts in 10 minutes");
    }
}
