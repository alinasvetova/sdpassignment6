// Concrete Strategy 3: Yoga
public class YogaCalorieCalculation implements ExerciseStrategy {
    /**
     * Implements the calorie calculation logic for Yoga or low-intensity activities.
     * Uses a low MET factor (~3.0).
     */
    @Override
    public double calculateCalories(int durationMinutes, double weightKg) {
        // Simplified Formula: MET * 3.5 * Weight(kg) * (Duration(min) / 200)
        final double MET = 3.0;
        double calories = MET * 3.5 * weightKg * (durationMinutes / 200.0);

        return Math.round(calories * 100.0) / 100.0;
    }
}
