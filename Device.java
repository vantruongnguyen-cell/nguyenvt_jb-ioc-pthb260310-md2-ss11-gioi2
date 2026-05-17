package baigioi2;

public abstract class Device {
    private int id;
    private String name;

    public Device(int id, String name) {
        this.id = id;
        this.name = name;
    }

    abstract void turnOn();
    abstract void turnOff();

}
