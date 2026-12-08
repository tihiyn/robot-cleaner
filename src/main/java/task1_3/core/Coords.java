package task1_3.core;

public class Coords {
    private double x;
    private double y;

    public Coords() {
        this.x = 0.0;
        this.y = 0.0;
    }

    public Coords(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public void byX(double bias) {
        this.x += bias;
    }

    public void byY(double bias) {
        this.y += bias;
    }

    public void log() {
        System.out.printf("POS %f,%f\n", x, y);
    }
}
