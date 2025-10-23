// Concrete Strategy 1: Running
public class RunningCalorieCalculation implements ExerciseStrategy {
    /**
     * Implements the calorie calculation logic specific to running.
     * Uses a simplified MET (Metabolic Equivalent of Task) factor (~8.0).
     * The class is minimal and focused on this single, specific algorithm.
     */
    @Override
    public double calculateCalories(int durationMinutes, double weightKg) {
        // Simplified Formula: MET * 3.5 * Weight(kg) * (Duration(min) / 200)
        final double MET = 8.0;
        double calories = MET * 3.5 * weightKg * (durationMinutes / 200.0);

        // Rounding to two decimal places for cleaner output
        return Math.round(calories * 100.0) / 100.0;
    }
}
