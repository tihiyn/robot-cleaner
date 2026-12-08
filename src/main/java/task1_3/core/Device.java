package task1_3.core;

public enum Device {
    WATER("water"),
    SAOP("soap"),
    BRUSH("brush");

    public String name;

    private Device(String name) {
        this.name = name;
    }
}
