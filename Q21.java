// Q21
class Appliance {
    boolean isOn;
    Appliance() {
        this.isOn = false;
    }
    void turnOn() {
        this.isOn = true;
        System.out.println("Appliance is turned ON.");
    }
    void turnOff() {
        this.isOn = false;
        System.out.println("Appliance is turned OFF.");
    }
}
class Fan extends Appliance {
    void rotate() {
        if (isOn) {
            System.out.println("Fan is rotating.");
        } else {
            System.out.println("Fan cannot rotate, it's off.");
        }
    }
}
class CeilingFan extends Fan {
    int speed;
    CeilingFan() {
        super();
        this.speed = 0;
    }
    void setSpeed(int speed) {
        if (isOn) {
            this.speed = speed;
            System.out.println("Ceiling Fan speed set to: " + speed);
        } else {
            System.out.println("Ceiling Fan cannot set speed, it's off.");
        }
    }
    @Override
    void rotate() {
        if (isOn) {
            System.out.println("Ceiling Fan is rotating at speed: " + speed);
        } else {
            System.out.println("Ceiling Fan cannot rotate, it's off.");
        }
    }
}
public class Q21 {
    public static void main(String[] args) {
        CeilingFan livingRoomFan = new CeilingFan();
        livingRoomFan.turnOn();
        livingRoomFan.setSpeed(3);
        livingRoomFan.rotate();
        livingRoomFan.turnOff();
        livingRoomFan.rotate();
    }
}
