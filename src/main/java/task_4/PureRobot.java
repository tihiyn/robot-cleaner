package task_4;

import java.util.List;
import java.util.function.Consumer;

import task1_3.core.Device;

public class PureRobot {

    public record State(double x, double y, int angle, Device current) {}

    public static State move(Consumer<List<Object>> transfer, double dist, State state) {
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

    public static State turn(Consumer<List<Object>> transfer, int angle, State state) {
        final State newState = new State(
            state.x(),
            state.y(),
            (state.angle() + angle) % 360,
            state.current()
        );
        transfer.accept(List.of("ANGLE ", newState.angle()));
        return newState;
    }

    public static State set(Consumer<List<Object>> transfer, Device d, State state) {
        final State newState = new State(
            state.x(),
            state.y(),
            state.angle(),
            d
        );
        transfer.accept(List.of("STATE ", newState.current()));
        return newState;
    }

    public static State start(Consumer<List<Object>> transfer, State state) {
        transfer.accept(List.of("START WITH ", state.current()));
        return state;
    }

    public static State stop(Consumer<List<Object>> transfer, State state) {
        transfer.accept(List.of("STOP"));
        return state;
    }
}
