package task1_3;

import java.util.List;
import java.util.Scanner;

import task1_3.core.Device;
import task1_3.core.NonNegativeReal;
import task1_3.core.Robot;

public class RobotShell {
    private static void run(List<String> commands) {
        Robot robot = new Robot();
        for (String command : commands) {
            execute(robot, command);
        }
    }

    public static void main(String[] args) {
        if (args.length > 0) {
            run(List.of(args));
            return;
        }

        Robot robot = new Robot();
        try (Scanner input = new Scanner(System.in)) {
            while (input.hasNextLine()) {
                execute(robot, input.nextLine());
            }
        }
    }

    private static void execute(Robot robot, String command) {
        String[] words = command.strip().split("\\s+");
        String name = words[0];
        int expectedWords = switch (name) {
            case "move", "turn", "set" -> 2;
            case "start", "stop" -> 1;
            default -> 0;
        };
        if (expectedWords == 0) {
            warn("неизвестная команда", command);
            return;
        }
        if (words.length != expectedWords) {
            warn(expectedWords == 2 ? "ожидается один аргумент" : "команда без аргументов", command);
            return;
        }

        try {
            switch (name) {
                case "move" -> {
                    double distance = Double.parseDouble(words[1]);
                    if (!Double.isFinite(distance)) {
                        warn("расстояние должно быть конечным числом", command);
                    } else if (distance < 0) {
                        warn("расстояние должно быть неотрицательным", command);
                    } else {
                        robot.move(new NonNegativeReal(distance));
                    }
                }
                case "turn" -> robot.turn(Integer.parseInt(words[1]));
                case "set" -> {
                    Device device = switch (words[1]) {
                        case "water" -> Device.WATER;
                        case "soap" -> Device.SAOP;
                        case "brush" -> Device.BRUSH;
                        default -> null;
                    };
                    if (device == null) {
                        warn("неизвестное устройство", command);
                    } else {
                        robot.set(device);
                    }
                }
                case "start" -> robot.start();
                case "stop" -> robot.stop();
            }
        } catch (NumberFormatException e) {
            warn("неверное числовое значение", command);
        }
    }

    private static void warn(String reason, String command) {
        System.err.printf("Предупреждение: %s — «%s»%n", reason, command);
    }
}
