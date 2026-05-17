package baigioi2;

public class Main {
    public static void main(String[] args) {
        Device[] device = {
                new SmartPhone(1, "iPhone"),
                new Laptop(2, "Lenovo"),
                new Television(3, "SONY")
        };
        for(Device d : device){
            d.turnOn();
            d.turnOff();
            if(d instanceof Connectable){
                ((Connectable)d).connectWifi();
            }
            if(d instanceof Chargeable){
                ((Chargeable)d).charge();
            }
            System.out.println("-----------------");
        }
    }
}
