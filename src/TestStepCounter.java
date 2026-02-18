public class TestStepCounter {
    public static void main(String[] args) {
        StepCounter userA = new StepCounter();
        StepCounter userB = new StepCounter();

        userA.walk(1000);
        userB.walk(2000);

        System.out.println("UserA steps: " + userA.getIndividualSteps());
        System.out.println("UserB steps: " + userB.getIndividualSteps());
        System.out.println("Total steps: " + StepCounter.getTotalSteps());

        StepCounter.resetGlobalSteps();
        System.out.println("After reset: " + StepCounter.getTotalSteps());
    }
}