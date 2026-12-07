package task2;

import java.util.List;
import java.util.Scanner;

public class RobotProcedure {
    private static double x;
    private static double y;
    private static int angle;

    private static final int WATER = 0;
    private static final int SOAP = 1;
    private static final int BRUSH = 2;
    private static int device = WATER;
    private static boolean isOn = false;

    public static void main(String[] args) {
        if (args.length > 0) {
            run(List.of(args));
            return;
        }
        try (Scanner input = new Scanner(System.in)) {
            while (input.hasNextLine()) {
                execute(input.nextLine());
            }
        }
    }

    private static void run(List<String> commands) {
        for (String command : commands) {
            execute(command);
        }
    }

    private static void execute(String command) {
        final String[] words = command.strip().split("\\s+");
        final String name = words[0];
        final int expectedWords = countExpectedWords(command, name);
        if (expectedWords == 0) {
            warn("неизвестная команда", command);
            return;
        }
        if (words.length != expectedWords) {
            warn(expectedWords == 2 ? "ожидается один аргумент" : "команда без аргументов", command);
            return;
        }
        applyCommand(command, name, words);
    }

    private static int countExpectedWords(String command, String name) {
        return switch (name) {
            case "move", "turn", "set" -> 2;
            case "start", "stop" -> 1;
            default -> 0;
        };
    }

    private static void applyCommand(String command, String name, String[] words) {
        try {
            switch (name) {
                case "move" -> move(words[1]);
                case "turn" -> turn(words[1]);
                case "set" -> set(command, words[1]);
                case "start" -> start();
                case "stop" -> stop();
            }
        } catch (NumberFormatException e) {
            warn("неверное числовое значение", command);
        }
    }

    private static void move(String rawDistance) {
        final int distance = Integer.parseInt(rawDistance);
        x += distance * Math.cos(Math.toRadians(angle));
        y += distance * Math.sin(Math.toRadians(angle));
        System.out.printf("POS %f,%f\n", x, y);
    }

    private static void turn(String rawAngle) {
        angle += normalize(Integer.parseInt(rawAngle));
        System.out.printf("ANGLE %d\n", angle);
    }

    private static void set(String command, String rawDevice) {
        if (isOn) {
            warn("текущее устройство очистки ещё активно", command);
            return;
        }
        switch (rawDevice) {
            case "water" -> device = WATER;
            case "soap" -> device = SOAP;
            case "brush" -> device = BRUSH;
            default -> {
                warn("неизвестное устройство", command);
                return;
            }
        };
        System.out.printf("STATE %s\n", rawDevice);
    }

    private static void start() {
        isOn = true;
        final String d = switch (device) {
            case WATER -> "water";
            case SOAP -> "soap";
            case BRUSH -> "brush";
            default -> null;
        };
        System.out.printf("START WITH %s\n", d);
    }

    private static void stop() {
        isOn = false;
        System.out.println("STOP");
    }

    private static int normalize(int degrees) {
        return degrees % 360;
    }

    private static void warn(String reason, String command) {
        System.err.printf("Предупреждение: %s — «%s»%n", reason, command);
    }
}
