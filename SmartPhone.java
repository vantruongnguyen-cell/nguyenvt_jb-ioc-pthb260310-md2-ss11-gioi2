package baigioi2;

public class SmartPhone extends Device implements Connectable, Chargeable {
    public SmartPhone(int id, String name) {
        super(id, name);
    }
    @Override
    public void turnOn(){
        System.out.println("SmartPhone turned on");
    }
    public void turnOff(){
        System.out.println("SmartPhone turned off");
    }
    @Override
    public void connectWifi() {
        System.out.println("SmartPhone connected Wifi");
    }
    @Override
    public void charge(){
        System.out.println("SmartPhone charged");
    }
}
