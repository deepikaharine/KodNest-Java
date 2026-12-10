public class Mobile {
    String brand;
    String model;
    double price;
    int batteryPercentage;
    boolean is5G;

    void makeCall() {
        System.out.println("Making a call");
    }

    void sendMessage() {
        System.out.println("Sending a message");
    }

    void playMusic() {
        System.out.println("Playing music");
    }

    void chargeMobile() {
        batteryPercentage += 10;
        System.out.println(batteryPercentage);
    }
}
