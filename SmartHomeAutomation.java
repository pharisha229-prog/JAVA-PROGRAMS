
class SmartDevice {
    final int deviceId;

    SmartDevice(int deviceId) {
        this.deviceId = deviceId;
    }

    void switchOn() {
        System.out.println("Device is switched ON");
    }

    void switchOff() {
        System.out.println("Device is switched OFF");
    }

    void displayDeviceId() {
        System.out.println("Device ID: " + deviceId);
    }
}

class SmartLight extends SmartDevice {

    SmartLight(int deviceId) {
        super(deviceId);
    }

    @Override
    void switchOn() {
        System.out.println("Smart Light is ON - Light is glowing");
    }
}

class SmartFan extends SmartDevice {

    SmartFan(int deviceId) {
        super(deviceId);
    }

    @Override
    void switchOn() {
        System.out.println("Smart Fan is ON - Fan is rotating");
    }
}

class SmartAC extends SmartDevice {

    SmartAC(int deviceId) {
        super(deviceId);
    }

    @Override
    void switchOn() {
        System.out.println("Smart AC is ON - Cooling started");
    }
}

public class SmartHomeAutomation {
    public static void main(String[] args) {

        SmartLight light = new SmartLight(101);
        SmartFan fan = new SmartFan(102);
        SmartAC ac = new SmartAC(103);

        System.out.println("SMART LIGHT");
        light.displayDeviceId();
        light.switchOn();
        light.switchOff();

        System.out.println();

        System.out.println("SMART FAN");
        fan.displayDeviceId();
        fan.switchOn();
        fan.switchOff();

        System.out.println();

        System.out.println("SMART AC");
        ac.displayDeviceId();
        ac.switchOn();
        ac.switchOff();
    }
}
