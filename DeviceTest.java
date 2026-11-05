import java.util.ArrayList;

public class DeviceTest {
    public static void main(String[] args){
        Device phone1 = new Smartphone("Apple", "iPhone 13", 6.1);
        Device phone2 = new Smartphone("Google", "Pixel 11", 6.3);
        Device laptop1 = new Laptop("Acer", "Chromebook Plus", "Intel Core Ultra 5 115U");
        Device laptop2 = new Laptop("ThinkPad", "E14 Gen 4", "AMD Ryzen AI 300");

        ArrayList<Device> devices = new ArrayList<>();
        devices.add(phone1);
        devices.add(phone2);
        devices.add(laptop1);
        devices.add(laptop2);

        System.out.println("Electronic Devices\n------------------\n");

        for(Device device : devices){
            device.turnOn();
            System.out.println();
        }
    }
}
