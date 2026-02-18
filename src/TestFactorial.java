public class TestFactorial {

    public static void main(String[] args) {

        StopWatch stopwatch = new StopWatch();
        int iterations = 1_000_000;
        int number = 20;

        // Measure Recursive
        stopwatch.start();
        for (int i = 0; i < iterations; i++) {
            MathTool.factorialRecursive(number);
        }
        stopwatch.stop();
        long recursiveTime = stopwatch.getElapsedTime();

        // Measure Iterative
        stopwatch.start();
        for (int i = 0; i < iterations; i++) {
            MathTool.factorialIterative(number);
        }
        stopwatch.stop();
        long iterativeTime = stopwatch.getElapsedTime();

        System.out.println("Recursive Time: " + recursiveTime + " ms");
        System.out.println("Iterative Time: " + iterativeTime + " ms");
    }
}
