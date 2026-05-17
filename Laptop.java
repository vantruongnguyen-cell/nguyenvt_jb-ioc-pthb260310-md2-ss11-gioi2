package baigioi2;

public class Laptop extends Device implements Connectable, Chargeable {
    public Laptop(int id, String name){
        super(id, name);
    }
    public void turnOn(){
        System.out.println("Laptop turned on");
    }
    public void turnOff(){
        System.out.println("Laptop turned off");
    }
    public void connectWifi(){
        System.out.println("Laptop connected");
    }
    public void charge(){
        System.out.println("Laptop charged");
    }
}
