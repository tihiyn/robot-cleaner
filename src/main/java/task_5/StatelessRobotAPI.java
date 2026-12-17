package task_5;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.Consumer;

import task1_3.core.Device;
import task_4.PureRobot;

public class StatelessRobotAPI {
    private final Consumer<List<Object>> toCleaner = msgs -> {
        msgs.forEach(System.out::print);
        System.out.println();
    };

    @FunctionalInterface
    private interface Command extends BiConsumer<PureRobot.State, Consumer<PureRobot.State>> {}

    public void activate(List<String> code) {
        List<Command> steps = code.stream()
            .map(command -> command.strip().split("\\s+"))
            .map(this::parse)
            .toList();
        run(steps, new PureRobot.State(0, 0, 0, Device.WATER), state -> {
            System.out.println();
            System.out.println("Cleaning is finished:");
            System.out.printf("X: %f\n", state.x());
            System.out.printf("Y: %f\n", state.y());
            System.out.printf("ANGLE: %d\n", state.angle());
            System.out.printf("DEVICE: %s\n", state.current().name());
        });
    }

    private Command parse(String[] cmd) {
        return switch (cmd[0]) {
            case "move" -> (current, next) -> next.accept(PureRobot.move(toCleaner, Double.parseDouble(cmd[1]), current));
            case "turn" -> (current, next) -> next.accept(PureRobot.turn(toCleaner, Integer.parseInt(cmd[1]), current));
            case "set" -> (current, next) -> next.accept(PureRobot.set(toCleaner, Device.valueOf(cmd[1]), current));
            case "start" -> (current, next) -> next.accept(PureRobot.start(toCleaner, current));
            case "stop" -> (current, next) -> next.accept(PureRobot.stop(toCleaner, current));
            default -> (current, next) -> {
                System.err.printf("Invalid command: %s\n", cmd[0]);
                next.accept(current);
            };
        };
    }

    private void run(List<Command> commands, PureRobot.State current, Consumer<PureRobot.State> onDone) {
        if (commands.isEmpty()) {
            onDone.accept(current);
            return;
        }
        Command command = car(commands);
        command.accept(current, newState -> run(cdr(commands),newState, onDone));
    }

    private <T> T car(List<T> lst) {
        return lst.getFirst();
    }

    private <T> List<T> cdr(List<T> lst) {
        return new ArrayList<>(lst.subList(1, lst.size()));
    }
}
