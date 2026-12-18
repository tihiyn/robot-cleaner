package task_6;

import java.util.List;
import java.util.function.Consumer;

import task1_3.core.Device;
import task_4.PureRobot;

class HipsterRobotAPI implements IRobotAPI {
    private PureRobot.State state = new PureRobot.State(0, 0, 0, Device.WATER);

    private final Consumer<List<Object>> toCleaner = msgs -> {
        msgs.forEach(System.out::print);
        System.out.println();
    };

    @Override
    public PureRobot.State activate(List<String> code) {
        for (String command: code) {
            String[] cmd = command.strip().split("\\s+");
            return switch (cmd[0]) {
                case "move" -> PureRobot.move(toCleaner, Double.parseDouble(cmd[1]), this.state);
                case "turn" -> PureRobot.turn(toCleaner, Integer.parseInt(cmd[1]), this.state);
                case "set" -> PureRobot.set(toCleaner, Device.valueOf(cmd[1]), this.state);
                case "start" -> PureRobot.start(toCleaner, this.state);
                case "stop" -> PureRobot.stop(toCleaner, this.state);
                default -> this.state;
            };
        }
        return this.state;
    }

    @Override
    public double getX() {
        return this.state.x();
    }

    @Override
    public double getY() {
        return this.state.y();
    }

    @Override
    public double getAngle() {
        return this.state.angle();
    }

    @Override
    public String getCurrent() {
        return this.state.current().name();
    }
}
