package task1_3.core;

public class SLAM {
    private final Coords coords;
    private final Angle angle;

    public SLAM() {
        this.coords = new Coords();
        this.angle = new Angle();
    }

    public void move(NonNegativeReal distance) {
        final double radians = angle.radians();
        coords.byX(distance.toDouble() * Math.cos(radians));
        coords.byY(distance.toDouble() * Math.sin(radians));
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
