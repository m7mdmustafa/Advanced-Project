package enrollment;

import activities.SportsActivity;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;

public class Schedule {

    // Attributes
    private String id;
    private SportsActivity activity;
    private String day;
    private String startTime;
    private String endTime;
    private String room;

    // Constructor
    public Schedule(
            String id,
            SportsActivity activity,
            String day,
            String startTime,
            String endTime,
            String room) {

        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Schedule ID cannot be empty."
            );
        }

        if (activity == null) {
            throw new IllegalArgumentException(
                "Activity cannot be null."
            );
        }

        if (day == null || day.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Day cannot be empty."
            );
        }

        if (room == null || room.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Room cannot be empty."
            );
        }

        LocalTime start;
        LocalTime end;

        try {
            start = LocalTime.parse(startTime);
            end = LocalTime.parse(endTime);

        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException(
                "Time must follow HH:mm format."
            );
        }

        if (!end.isAfter(start)) {
            throw new IllegalArgumentException(
                "End time must be after start time."
            );
        }

        this.id = id.trim();
        this.activity = activity;
        this.day = day.trim();
        this.startTime = start.toString();
        this.endTime = end.toString();
        this.room = room.trim();
    }

    // Getters
    public String getId() {
        return id;
    }

    public SportsActivity getActivity() {
        return activity;
    }

    public String getDay() {
        return day;
    }

    public String getStartTime() {
        return startTime;
    }

    public String getEndTime() {
        return endTime;
    }

    public String getRoom() {
        return room;
    }

    // Check Schedule Overlap
    public boolean overlaps(Schedule other) {

        if (other == null) {
            throw new IllegalArgumentException(
                "Schedule cannot be null."
            );
        }

        if (!this.day.equalsIgnoreCase(other.day)) {
            return false;
        }

        LocalTime thisStart = LocalTime.parse(this.startTime);
        LocalTime thisEnd = LocalTime.parse(this.endTime);

        LocalTime otherStart = LocalTime.parse(other.startTime);
        LocalTime otherEnd = LocalTime.parse(other.endTime);

        return thisStart.isBefore(otherEnd) &&
               otherStart.isBefore(thisEnd);
    }

    // Generate Schedule Report
    public String reportLine() {

        return "Schedule ID: " + id +
               " | Activity: " + activity.getName() +
               " | Day: " + day +
               " | Start: " + startTime +
               " | End: " + endTime +
               " | Room: " + room;
    }
}