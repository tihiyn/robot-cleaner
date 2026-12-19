package task_7;

import java.util.List;
import java.util.function.BiFunction;
import java.util.function.Function;

import task1_3.core.Device;
import task_4.PureRobot;

public class FunctionalDI {
    private PureRobot.State state = new PureRobot.State(0, 0, 0, Device.WATER);

    private final BiFunction<Double, PureRobot.State, PureRobot.State> MOVE;
    private final BiFunction<Integer, PureRobot.State, PureRobot.State> TURN;
    private final BiFunction<Device, PureRobot.State, PureRobot.State> SET;
    private final Function<PureRobot.State, PureRobot.State> START;
    private final Function<PureRobot.State, PureRobot.State> STOP;

    public FunctionalDI(
        BiFunction<Double, PureRobot.State, PureRobot.State> move,
        BiFunction<Integer, PureRobot.State, PureRobot.State> turn,
        BiFunction<Device, PureRobot.State, PureRobot.State> set,
        Function<PureRobot.State, PureRobot.State> start,
        Function<PureRobot.State, PureRobot.State> stop
    ) {
        this.MOVE = move;
        this.TURN = turn;
        this.SET = set;
        this.START = start;
        this.STOP = stop;
    }

    record Command (String s, Function<PureRobot.State, PureRobot.State> f) {}

    public void activate(List<Command> commands) {
        for (Command command: commands) {
            String[] cmd = command.s().strip().split("\\s+");
            switch (cmd[0]) {
                case "move" -> this.state = MOVE.apply(Double.parseDouble(cmd[1]), this.state);
                case "turn" -> this.state = TURN.apply(Integer.parseInt(cmd[1]), this.state);
                case "set" -> this.state = SET.apply(Device.valueOf(cmd[1]), this.state);
                case "start" -> this.state = START.apply(this.state);
                case "stop" -> this.state = STOP.apply(this.state);
                default -> {}
            };
        }
    }

    public double getX() {
        return this.state.x();
    }

    public double getY() {
        return this.state.y();
    }

    public double getAngle() {
        return this.state.angle();
    }

    public String getCurrent() {
        return this.state.current().name();
    }
}
