package task1.core;

public class SLAM {
    private final Coords coords;
    private final Angle angle;

    public SLAM() {
        this.coords = new Coords();
        this.angle = new Angle();
    }

    public void move(double distance) {
        final double radians = angle.radians();
        coords.byX(distance * Math.cos(radians));
        coords.byY(distance * Math.sin(radians));
    }

    public void turn(int angle) {
        this.angle.rotate(angle);
    }

    public void logCoords() {
        this.coords.log();
    }

    public void logAngle() {
        this.angle.log();
    }
}
