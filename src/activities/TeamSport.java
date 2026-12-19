package activities;

import people.Coach;

public class TeamSport extends SportsActivity {

    // Additional Attribute
    private int teamSize;

    // Constructor
    public TeamSport(
            String id,
            String name,
            Coach coach,
            int capacity,
            double baseFee,
            int teamSize) {

        super(id, name, coach, capacity, baseFee);

        if (teamSize <= 0) {
            throw new IllegalArgumentException(
                "Team size must be greater than zero."
            );
        }

        this.teamSize = teamSize;
    }

    // Getter
    public int getTeamSize() {
        return teamSize;
    }

    // Calculate Monthly Fee
    @Override
    public double calculateMonthlyFee() {

        return getBaseFee() * teamSize;
    }

    // Get Activity Category
    @Override
    public String getCategory() {
        return "Team Sport";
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