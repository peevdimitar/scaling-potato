import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class CurrentTime {

    public static void printCurrentTime() {
        LocalTime now = LocalTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");
        System.out.println("Current time: " + now.format(formatter));
    }

    public static void main(String[] args) {
        printCurrentTime();
    }
}
