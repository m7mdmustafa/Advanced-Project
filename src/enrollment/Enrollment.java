package enrollment;

import people.Member;
import activities.SportsActivity;

public class Enrollment {

    // Attributes
    private String id;
    private Member member;
    private SportsActivity activity;
    private double amountDue;
    private double amountPaid;

    // Constructor
    public Enrollment(
            String id,
            Member member,
            SportsActivity activity) {

        if (member == null || activity == null) {
            throw new IllegalArgumentException(
                "Member and Activity cannot be null."
            );
        }

        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Enrollment ID cannot be empty."
            );
        }

        this.id = id.trim();
        this.member = member;
        this.activity = activity;

        this.amountDue = activity.calculateMonthlyFee();
        this.amountPaid = 0.0;
    }

    // Getters
    public String getId() {
        return id;
    }

    public Member getMember() {
        return member;
    }

    public SportsActivity getActivity() {
        return activity;
    }

    public double getAmountDue() {
        return amountDue;
    }

    public double getAmountPaid() {
        return amountPaid;
    }

    // Add Payment
    public void addPayment(double amount) {

        if (amount <= 0) {
            throw new IllegalArgumentException(
                "Payment must be greater than zero."
            );
        }

        if (amount > getBalance()) {
            throw new IllegalArgumentException(
                "Payment exceeds the remaining balance."
            );
        }

        amountPaid += amount;
    }

    // Get Remaining Balance
    public double getBalance() {
        return amountDue - amountPaid;
    }

    // Check Payment Status
    public boolean isFullyPaid() {
        return Double.compare(getBalance(), 0.0) == 0;
    }

    // Generate Enrollment Report
    public String reportLine() {

        return "Enrollment ID: " + id +
               " | Member: " + member +
               " | Activity: " + activity.getName() +
               " | Amount Due: " + amountDue +
               " | Amount Paid: " + amountPaid +
               " | Balance: " + getBalance() +
               " | Fully Paid: " + isFullyPaid();
    }
}