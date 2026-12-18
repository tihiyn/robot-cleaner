package task_6;

import java.util.List;

public class Client {
    private final IRobotAPI robotAPI;

    public Client(IRobotAPI robotAPI) {
        this.robotAPI = robotAPI;
    }

    public void run() {
        robotAPI.activate(List.of(
            "start",
            "move 7",
            "stop",
            "fdvfv 5",
            "set SOAP",
            "start",
            "turn -90",
            "move 10",
            "stop"
        ));
        System.out.println(robotAPI.getX());
        System.out.println(robotAPI.getY());
        System.out.println(robotAPI.getAngle());
        System.out.println(robotAPI.getCurrent());
    }

}
