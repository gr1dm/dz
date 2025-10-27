import com.sibsutis.Printable;
import com.sibsutis.devices.Device;
import com.sibsutis.devices.PersonalComputer;
import com.sibsutis.devices.Phone;

public class Maine {
    public static void main(String[] args) {
        // Создаем устройства
        Device pc1 = new PersonalComputer(1, 70000);
        Device pc2 = new PersonalComputer(2, 50000);
        Device phone1 = new Phone(3, 15000);
        Device phone2 = new Phone(4, 20000);
        
        // Используем метод sprint() из интерфейса Printable
        Printable[] devices = {pc1, pc2, phone1, phone2};
        
        for (Printable device : devices) {
            System.out.println(device.sprint());
        }
        
        // Тестируем getDeviceType()
        System.out.println("\nТипы устройств:");
        for (Printable device : devices) {
            Device dev = (Device) device;
            System.out.println("ID " + dev.getId() + ": " + dev.getDeviceType());
        }
        
        // Тестируем equals и hashCode
        Device pc3 = new PersonalComputer(1, 50000, "192.168.1.100");
        System.out.println("\nТестирование equals и hashCode:");
        System.out.println("pc1.equals(pc3): " + pc1.equals(pc3));
        System.out.println("pc1 hashCode: " + pc1.hashCode());
        System.out.println("pc3 hashCode: " + pc3.hashCode());
        
        Device phone3 = new Phone(3, 30000, "192.168.1.101");
        System.out.println("phone1.equals(phone3): " + phone1.equals(phone3));
        System.out.println("phone1 hashCode: " + phone1.hashCode());
        System.out.println("phone3 hashCode: " + phone3.hashCode());
    }
}