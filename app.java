import java.time.LocalTime;
import java.util.Scanner;

public class AlarmClock {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter alarm time (HH MM SS): ");
        int hour = scanner.nextInt();
        int minute = scanner.nextInt();
        int second = scanner.nextInt();

        LocalTime alarmTime = LocalTime.of(hour, minute, second);

        System.out.println("Alarm set for: " + alarmTime);

        while (true) {
            LocalTime currentTime = LocalTime.now();

            // Print current time
            System.out.print("\rCurrent Time: " + currentTime.withNano(0));

            // Check if alarm time matches
            if (currentTime.getHour() == alarmTime.getHour() &&
                currentTime.getMinute() == alarmTime.getMinute() &&
                currentTime.getSecond() == alarmTime.getSecond()) {

                System.out.println("\n⏰ Alarm Ringing!");
                
                // Beep sound (works in many systems)
                for (int i = 0; i < 5; i++) {
                    System.out.print("\007"); // beep
                    try {
                        Thread.sleep(1000);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
                break;
            }

            try {
                Thread.sleep(1000); // wait 1 second
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        scanner.close();
    }
}
