package task_5;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<String> code = List.of(
            "start",
            "move 7",
            "stop",
            "fdvfv 5",
            "set SOAP",
            "start",
            "turn -90",
            "move 10",
            "stop"
        );
        StatelessRobotAPI api = new StatelessRobotAPI();
        api.activate(code);
    }
}
