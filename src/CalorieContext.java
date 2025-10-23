// The Context Class
public class CalorieContext {

    // The Context maintains a reference to a Strategy object.
    private ExerciseStrategy strategy;

    /**
     * Initializes the context with a specific exercise strategy.
     * * @param strategy The initial algorithm to be used for calculation.
     */
    public CalorieContext(ExerciseStrategy strategy) {
        // Dependency Injection: the client provides the strategy
        this.strategy = strategy;
    }

    /**
     * Allows the client to replace the strategy object dynamically (at runtime).
     * This enables flexible switching between workout types.
     * * @param strategy The new strategy to use.
     */
    public void setStrategy(ExerciseStrategy strategy) {
        this.strategy = strategy;
    }

    /**
     * Executes the calorie calculation using the currently set strategy.
     * The context delegates the core logic to the strategy object.
     * * @param durationMinutes Duration of the workout.
     * @param weightKg User's weight.
     * @return The calculated calories from the concrete strategy.
     */
    public double estimateCaloriesBurned(int durationMinutes, double weightKg) {
        System.out.println("Context: Preparing calculation for " + durationMinutes + " min workout...");

        // Delegation: Calling the common interface method.
        double calories = strategy.calculateCalories(durationMinutes, weightKg);
        return calories;
    }
}
