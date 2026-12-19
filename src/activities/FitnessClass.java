package activities;

import people.Coach;

public class FitnessClass extends SportsActivity {

    // Additional Attribute
    private String level;

    // Constructor
    public FitnessClass(
            String id,
            String name,
            Coach coach,
            int capacity,
            double baseFee,
            String level) {

        super(id, name, coach, capacity, baseFee);

        if (level == null ||
            (!level.equalsIgnoreCase("Beginner") &&
             !level.equalsIgnoreCase("Intermediate") &&
             !level.equalsIgnoreCase("Advanced"))) {

            throw new IllegalArgumentException(
                "Level must be Beginner, Intermediate, or Advanced."
            );
        }

        this.level = level.trim();
    }

    // Getter
    public String getLevel() {
        return level;
    }

    // Calculate Monthly Fee
    @Override
    public double calculateMonthlyFee() {

        switch (level.toLowerCase()) {

            case "beginner":
                return getBaseFee();

            case "intermediate":
                return getBaseFee() * 1.2;

            case "advanced":
                return getBaseFee() * 1.5;

            default:
                throw new IllegalStateException(
                    "Invalid fitness class level."
                );
        }
    }

    // Get Activity Category
    @Override
    public String getCategory() {
        return "Fitness Class";
    }

    // Compare Activities by Monthly Fee
    @Override
    public int compareTo(SportsActivity other) {

        return Double.compare(
            this.calculateMonthlyFee(),
            other.calculateMonthlyFee()
        );
    }
}