public class PositiveCounter {

    public static int countPositive(int a, int b) {
        int[] numbers = {a, b};
        int count = 0;

        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] > 0) {
                count++;
            }
        }

        return count;
    }
}
