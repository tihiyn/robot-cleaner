package task1_3.core;

public class Angle {
    private int degrees;

    public Angle() {
        this.degrees = 0;
    }

    public void rotate(int degrees) {
        final int normalized = normalize(degrees);
        this.degrees += normalized;
    }

    public double radians() {
        return Math.toRadians(this.degrees);
    }

    public void log() {
        System.out.printf("ANGLE %d\n", degrees);
    }

    private int normalize(int degrees) {
        return degrees % 360;
    }
}
