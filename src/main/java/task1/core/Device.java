package task1.core;

public enum Device {
    WATER("water"),
    SAOP("soap"),
    BRUSH("brush");

    public String name;

    private Device(String name) {
        this.name = name;
    }
}
