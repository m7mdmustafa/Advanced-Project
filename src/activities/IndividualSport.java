package activities;

import people.Coach;

public class IndividualSport extends SportsActivity {

    // Additional Attribute
    private int sessionsPerWeek;

    // Constructor
    public IndividualSport(
            String id,
            String name,
            Coach coach,
            int capacity,
            double baseFee,
            int sessionsPerWeek) {

        super(id, name, coach, capacity, baseFee);

        if (sessionsPerWeek <= 0) {
            throw new IllegalArgumentException(
                "Sessions per week must be greater than zero."
            );
        }

        this.sessionsPerWeek = sessionsPerWeek;
    }

    // Getter
    public int getSessionsPerWeek() {
        return sessionsPerWeek;
    }

    // Calculate Monthly Fee
    @Override
    public double calculateMonthlyFee() {

        return getBaseFee() * (1 + 0.10 * sessionsPerWeek);
    }

    // Get Activity Category
    @Override
    public String getCategory() {
        return "Individual Sport";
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