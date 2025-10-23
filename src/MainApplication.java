// The Client Code (main application entry point)
public class MainApplication {

    /**
     * The main method acts as the Client Code.
     * It creates strategies, configures the Context, and uses it
     * to execute different algorithms dynamically.
     * * @param args Command line arguments (unused).
     */
    public static void main(String[] args) {
        double userWeightKg = 70.0;

        System.out.println("--- 1. Initial Strategy: Running (60 min) ---");

        // 1. Client creates the initial strategy object (Running)
        ExerciseStrategy runningStrategy = new RunningCalorieCalculation();

        // 2. Client creates the Context, injecting the strategy
        CalorieContext context = new CalorieContext(runningStrategy);

        // 3. Client executes the operation via the Context
        double caloriesRun = context.estimateCaloriesBurned(60, userWeightKg);
        System.out.println("Client Result (Running): Burned " + caloriesRun + " Kcal.\n");


        System.out.println("--- 2. Dynamic Strategy Switch: Swimming (30 min) ---");

        // 1. Client creates a new strategy object (Swimming)
        ExerciseStrategy swimmingStrategy = new SwimmingCalorieCalculation();

        // 2. Client changes the strategy on the existing Context object
        context.setStrategy(swimmingStrategy);

        // 3. Client executes the operation again (Context uses the new algorithm)
        double caloriesSwim = context.estimateCaloriesBurned(30, userWeightKg);
        System.out.println("Client Result (Swimming): Burned " + caloriesSwim + " Kcal.\n");


        System.out.println("--- 3. New Strategy Execution: Yoga (90 min) ---");

        // Using an anonymous object to show another way to pass the strategy
        context.setStrategy(new YogaCalorieCalculation());

        double caloriesYoga = context.estimateCaloriesBurned(90, userWeightKg);
        System.out.println("Client Result (Yoga): Burned " + caloriesYoga + " Kcal.");
    }
}
