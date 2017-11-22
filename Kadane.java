public class Kadane {
    public static final class Result {
        public final long sum;
        public final int start;
        public final int endExclusive;

        private Result(long sum, int start, int endExclusive) {
            this.sum = sum;
            this.start = start;
            this.endExclusive = endExclusive;
        }
    }

    public static Result maximumSubarray(int[] values) {
        if (values.length == 0) throw new IllegalArgumentException("Expected a nonempty array");

        long currentSum = values[0];
        long bestSum = currentSum;
        int currentStart = 0;
        int bestStart = 0;
        int bestEnd = 1;
        for (int i = 1; i < values.length; i++) {
            if (currentSum < 0) {
                currentSum = values[i];
                currentStart = i;
            } else {
                currentSum += values[i];
            }
            if (currentSum > bestSum) {
                bestSum = currentSum;
                bestStart = currentStart;
                bestEnd = i + 1;
            }
        }
        return new Result(bestSum, bestStart, bestEnd);
    }

    public static void main(String[] args) {
        int[] values = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
        Result best = maximumSubarray(values);
        System.out.printf("Sum %d, indices [%d, %d)%n", best.sum, best.start, best.endExclusive);
    }
}
