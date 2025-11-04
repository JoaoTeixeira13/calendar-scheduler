import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import java.util.Map;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        BookingCalendar calendar = new BookingCalendar();

        List<Event> eventListTestData = List.of(
                new Event(LocalDateTime.of(2025, 10, 10, 9, 0), LocalDateTime.of(2025, 10, 10, 12, 0), Event.EventType.OPENING),
                new Event(LocalDateTime.of(2025, 10, 10, 13, 0), LocalDateTime.of(2025, 10, 10, 18, 0), Event.EventType.OPENING),
                new Event(LocalDateTime.of(2025, 10, 10, 9, 30), LocalDateTime.of(2025, 10, 10, 10, 0), Event.EventType.APPOINTMENT),

                new Event(LocalDateTime.of(2025, 10, 11, 14, 0), LocalDateTime.of(2025, 10, 11, 16, 0), Event.EventType.OPENING),
                new Event(LocalDateTime.of(2025, 10, 11, 15, 0), LocalDateTime.of(2025, 10, 11, 15, 30), Event.EventType.APPOINTMENT),

                new Event(LocalDateTime.of(2025, 10, 15, 14, 0), LocalDateTime.of(2025, 10, 15, 16, 0), Event.EventType.OPENING),
                new Event(LocalDateTime.of(2025, 10, 15, 15, 0), LocalDateTime.of(2025, 10, 15, 15, 30), Event.EventType.APPOINTMENT)
        );

        LocalDate startDate = LocalDate.of(2025, 10, 10);
        int rangeInDays = 7;
        int appointmentDuration = 30;

        Map<LocalDate, List<LocalTime>> availableAppointments = calendar.getAvailableAppointments(startDate, rangeInDays, appointmentDuration, eventListTestData);
        System.out.println("Available appointments are:");
        System.out.println(availableAppointments);
        for (LocalDate key : availableAppointments.keySet()) {
            System.out.printf("for date %s, following appointments available: %s%n", key, availableAppointments.get(key).toString());
        }
    }
}