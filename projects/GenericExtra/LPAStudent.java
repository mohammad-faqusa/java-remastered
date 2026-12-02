public class LPAStudent extends Student {

    private double percentCompletion;

    public LPAStudent() {
        percentCompletion = random.nextDouble(0, 100.001);
    }

    @Override
    public String toString() {
        return "%s %8.2f%%".formatted(super.toString(), percentCompletion);
    }
}
