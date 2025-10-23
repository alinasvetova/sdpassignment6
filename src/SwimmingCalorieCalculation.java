// Concrete Strategy 2: Swimming
public class SwimmingCalorieCalculation implements ExerciseStrategy {
    /**
     * Implements the calorie calculation logic for swimming.
     * Uses a moderate MET factor (~7.0) to reflect water resistance.
     * Each strategy encapsulates its own unique algorithm.
     */
    @Override
    public double calculateCalories(int durationMinutes, double weightKg) {
        // Simplified Formula: MET * 3.5 * Weight(kg) * (Duration(min) / 200)
        final double MET = 7.0;
        double calories = MET * 3.5 * weightKg * (durationMinutes / 200.0);

        return Math.round(calories * 100.0) / 100.0;
    }
}
