package task_4;

import java.util.List;
import java.util.function.Consumer;

import task1_3.core.Device;

public class PureRobot {

    record State(double x, double y, int angle, Device current) {}

    private State move(Consumer<List<Object>> transfer, double dist, State state) {
        final double radians = Math.toRadians(state.angle());
        final State newState = new State(
            state.x() + dist * Math.cos(radians),
            state.y() + dist * Math.sin(radians),
            state.angle(),
            state.current()
        );
        transfer.accept(List.of("POS ", newState.x(), " ", newState.y()));
        return newState;
    }

    private State turn(Consumer<List<Object>> transfer, int angle, State state) {
        final State newState = new State(
            state.x(),
            state.y(),
            (state.angle() + angle) % 360,
            state.current()
        );
        transfer.accept(List.of("ANGLE ", newState.angle()));
        return newState;
    }

    private State set(Consumer<List<Object>> transfer, Device d, State state) {
        final State newState = new State(
            state.x(),
            state.y(),
            state.angle(),
            d
        );
        transfer.accept(List.of("STATE ", newState.current()));
        return newState;
    }

    private State start(Consumer<List<Object>> transfer, State state) {
        transfer.accept(List.of("START WITH ", state.current()));
        return state;
    }

    private State stop(Consumer<List<Object>> transfer, State state) {
        transfer.accept(List.of("STOP"));
        return state;
    }

    public State make(Consumer<List<Object>> transfer, String command, State state) {
        String[] cmd = command.strip().split("\\s+");
        return switch (cmd[0]) {
            case "move" -> move(transfer, Double.parseDouble(cmd[1]), state);
            case "turn" -> turn(transfer, Integer.parseInt(cmd[1]), state);
            case "set" -> set(transfer, Device.valueOf(cmd[1]), state);
            case "start" -> start(transfer, state);
            case "stop" -> stop(transfer, state);
            default -> state;
        };
    }
}
