package task_4;

import java.util.List;
import java.util.Scanner;
import java.util.function.Consumer;

import task1_3.core.Device;

public class RobotAPI {
    private static PureRobot.State execute(String command, PureRobot.State state) {
        try {
            PureRobot robot = new PureRobot();
            Consumer<List<Object>> toCleaner = msgs -> {
                msgs.forEach(System.out::print);
                System.out.println();
            };
            return robot.make(toCleaner, command, state);
        } catch (NumberFormatException e) {
            warn("неверное числовое значение", command);
        } catch (IllegalArgumentException e) {
            warn(e.getMessage(), command);
        }
        return state;
    }

    private static void warn(String reason, String command) {
        System.err.printf("Предупреждение: %s — «%s»%n", reason, command);
    }

    public static void main(String[] args) {
        PureRobot.State state = new PureRobot.State(0, 0, 0, Device.WATER);
        if (args.length > 0) {
            for (String command : args) {
                state = execute(command, state);
            }
            return;
        }
        try (Scanner input = new Scanner(System.in)) {
            while (input.hasNextLine()) {
                state = execute(input.nextLine(), state);
            }
        }
    }
}
