// The Strategy Interface
public interface ExerciseStrategy {
    /**
     * Declares a common operation for all workout calorie calculation algorithms.
     * The CalorieContext will use this interface to call the specific algorithm.
     * * @param durationMinutes The total time spent on the exercise (in minutes).
     * @param weightKg The user's weight, crucial for calculation (in kg).
     * @return The estimated total calories burned (double).
     */
    double calculateCalories(int durationMinutes, double weightKg);
}
