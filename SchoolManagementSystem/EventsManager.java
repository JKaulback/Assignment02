package SchoolManagementSystem;

import java.util.ArrayList;
import java.util.List;

public class EventsManager {
    
    private List<Event> events;

    public EventsManager() {
        events = new ArrayList<>();
    }

    
    public void handleSchoolEvents(Event event) {
        events.add(event);
        System.out.println("Event scheduled: " + event.getEventName());
    }
}
