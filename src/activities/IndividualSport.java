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

        //input validation for sessionsPerWeek
        if (sessionsPerWeek <= 0) {
            throw new IllegalArgumentException(      
                "Sessions per week must be greater than zero."
            );                     // why illegal argument exception? because if the sessions per week is less than or equal to zero, it is not a valid value for the attribute. The number of sessions per week should be a positive integer, as it represents how many times the individual sport activity occurs in a week.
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