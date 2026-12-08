package task1_3.core;

import java.util.HashMap;
import java.util.Map;

public class Robot {
    private final SLAM SLAM;
    private final Devices devices;

    public Robot() {
        this.SLAM = new SLAM();
        this.devices = new Devices(Device.WATER);
    }

    public void move(NonNegativeReal distance) {
        this.SLAM.move(distance);
        this.SLAM.logCoords();
    }

    public void turn(int angle) {
        this.SLAM.turn(angle);
        this.SLAM.logAngle();
    }

    public void set(Device d) {
        this.devices.set(d);
        if (this.devices.getSetStatus() == Devices.SET_SUCCESS) {
            System.out.printf("STATE %s\n", d.name);
            return;
        }
        System.err.println("Предупреждение: текущее устройство очистки ещё активно");
    }

    public void start() {
        this.devices.start();
    }

    public void stop() {
        this.devices.stop();
    }

    private class Devices {
        private Device current;
        private int setStatus;

        private static final int SET_SUCCESS = 0;
        private static final int SET_CURRENT_IS_ACTIVE = 1;

        private static final Map<Device, Boolean> DEVICES_STATE_MAP = new HashMap<>(Map.of(
            Device.WATER, false,
            Device.SAOP, false,
            Device.BRUSH, false
        ));

        private Devices(Device cur) {
            this.current = cur;
            this.setStatus = SET_SUCCESS;
        }

        /*
        предусловие: текущее устройство очистки не должно быть запущено
        */
        private void set(Device d) {
            if (DEVICES_STATE_MAP.get(this.current)) {
                this.setStatus = SET_CURRENT_IS_ACTIVE;
                return;
            }
            this.current = d;
            this.setStatus = SET_SUCCESS;
        }

        private void start() {
            DEVICES_STATE_MAP.replace(this.current, true);
            System.out.printf("START WITH %s\n", current.name);
        }

        private void stop() {
            DEVICES_STATE_MAP.replace(this.current, false);
            System.out.println("STOP");
        }

        private int getSetStatus() {
            return this.setStatus;
        }
    }
}
