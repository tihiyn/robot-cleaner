package task_6;

import java.util.List;

import task_4.PureRobot;

public interface IRobotAPI {
    PureRobot.State activate(List<String> code);
    double getX();
    double getY();
    double getAngle();
    String getCurrent();
}
