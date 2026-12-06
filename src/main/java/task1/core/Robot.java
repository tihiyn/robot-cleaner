package task1.core;

import java.util.HashMap;
import java.util.Map;

public class Robot {
    private SLAM SLAM;
    private Device current;
    private static final Map<Device, Boolean> DEVICES = new HashMap<>(Map.of(
        Device.WATER, false,
        Device.SAOP, false,
        Device.BRUSH, false
    ));

    public Robot() {
        this.SLAM = new SLAM();
        this.current = Device.WATER;
    }

    public void move(double distance) {
        this.SLAM.move(distance);
        this.SLAM.logCoords();
    }

    public void turn(int angle) {
        this.SLAM.turn(angle);
        this.SLAM.logAngle();
    }

    public void set(Device d) {
        if (DEVICES.get(current)) {
            System.err.println("Предупреждение: текущее устройство очистки ещё активно");
            return;
        }
        this.current = d;
        System.out.printf("STATE %s\n", this.current.name);
    }

    public void start() {
        DEVICES.replace(current, true);
        System.out.printf("START WITH %s\n", this.current.name);
    }

    public void stop() {
        DEVICES.replace(current, false);
        System.out.println("STOP");
    }
}
