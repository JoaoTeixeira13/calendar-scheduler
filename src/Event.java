import java.time.LocalDateTime;

public class Event {

    LocalDateTime start;
    LocalDateTime end;
    EventType eventType;

    public Event(LocalDateTime start, LocalDateTime end, EventType eventType) {
        this.start = start;
        this.end = end;
        this.eventType = eventType;
    }

    public enum EventType {
        OPENING,
        APPOINTMENT
    }
}
