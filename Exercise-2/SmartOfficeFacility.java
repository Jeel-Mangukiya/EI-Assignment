// UltraSimpleSmartOffice.java
import java.util.*;

class OccupancySensor {
    private Runnable onEnter, onExit;
    public void setOnEnter(Runnable r) { this.onEnter = r; }
    public void setOnExit(Runnable r) { this.onExit = r; }

    public void setOccupied(boolean occ) {
        if (occ && onEnter != null) onEnter.run();
        if (!occ && onExit != null) onExit.run();
    }
}

class Light {
    private String id;
    public Light(String id) { this.id = id; }
    public void on() { System.out.println("Light " + id + " -> ON"); }
    public void off() { System.out.println("Light " + id + " -> OFF"); }
}

class HVAC {
    private String id;
    public HVAC(String id) { this.id = id; }
    public void start() { System.out.println("HVAC " + id + " -> STARTED"); }
    public void stop() { System.out.println("HVAC " + id + " -> STOPPED"); }
}

class MeetingScheduler {
    public void book(String room, String organizer) {
        System.out.println("Meeting booked in " + room + " by " + organizer);
    }
}

class SmartOfficeSystem {
    private Map<String, OccupancySensor> sensors = new HashMap<>();
    private Map<String, Light> lights = new HashMap<>();
    private Map<String, HVAC> hvacs = new HashMap<>();
    private MeetingScheduler scheduler = new MeetingScheduler();

    public void addRoom(String name) {
        OccupancySensor sensor = new OccupancySensor();
        Light light = new Light(name + "-Light");
        HVAC hvac = new HVAC(name + "-HVAC");

        sensor.setOnEnter(() -> { 
            System.out.println(name + " is now OCCUPIED"); 
            light.on(); 
            hvac.start(); 
        });
        sensor.setOnExit(() -> { 
            System.out.println(name + " is now EMPTY"); 
            light.off(); 
            hvac.stop(); 
        });

        sensors.put(name, sensor);
        lights.put(name, light);
        hvacs.put(name, hvac);

        System.out.println("Room added: " + name);
    }

    public void setOccupied(String room, boolean occupied) {
        if (sensors.containsKey(room)) sensors.get(room).setOccupied(occupied);
        else System.out.println("No such room: " + room);
    }

    public void bookMeeting(String room, String organizer) {
        scheduler.book(room, organizer);
    }
}

public class SmartOfficeFacility {
    public static void main(String[] args) {
        SmartOfficeSystem office = new SmartOfficeSystem();
        office.addRoom("ConferenceA");
        office.addRoom("Workspace1");

        office.bookMeeting("ConferenceA", "Alice");

        office.setOccupied("ConferenceA", true);
        office.setOccupied("ConferenceA", false);

        office.setOccupied("Workspace1", true);
        office.setOccupied("Workspace1", false);
    }
}
