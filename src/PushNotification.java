public class PushNotification extends Notification{
    int deviceId;

    public PushNotification(String recipient, int deviceId) {
        super(recipient);
        this.deviceId = deviceId;
    }

    @Override
    public void send() {
        System.out.println("Push на устройство: " + deviceId);
    }
}
