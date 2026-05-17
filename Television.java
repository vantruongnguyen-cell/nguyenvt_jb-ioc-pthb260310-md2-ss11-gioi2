package baigioi2;

public class Television extends Device implements Connectable {
    public Television(int id, String name) {
        super(id, name);
    }

    @Override
    public void turnOn(){
        System.out.println("Television turned on");
    }
    @Override
    public void turnOff(){
        System.out.println("Television turned off");
    }
    @Override
    public void connectWifi(){
        System.out.println("Television connected");
    }
}
