package activities;

import people.Coach;

public abstract class SportsActivity implements Comparable<SportsActivity> {

    // Attributes
    private String id;
    private String name;
    private Coach coach;
    private int capacity;
    private double baseFee;

    // Constructor
    public SportsActivity(String id, String name, Coach coach,
                          int capacity, double baseFee) {

        this.id = id;
        this.name = name;
        this.coach = coach;
        this.capacity = capacity;
        this.baseFee = baseFee;
    }

    // Getters
    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Coach getCoach() {
        return coach;
    }

    public int getCapacity() {
        return capacity;
    }

    public double getBaseFee() {
        return baseFee;
    }

    // Abstract Methods
    public abstract double calculateMonthlyFee();

    public abstract String getCategory();

    // Sorting
    @Override
    public abstract int compareTo(SportsActivity other);

    // Report
    public String reportLine() {
        return "ID: " + id +
               " | Name: " + name +
               " | Coach: " + coach +
               " | Category: " + getCategory() +
               " | Capacity: " + capacity +
               " | Monthly Fee: " + calculateMonthlyFee();
    }
}