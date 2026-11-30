public class Demo {

    public static void main(String[] args) {
        System.out.println("countPositive(5, 3) = " + PositiveCounter.countPositive(5, 3));
        System.out.println("countPositive(5, -3) = " + PositiveCounter.countPositive(5, -3));
        System.out.println("countPositive(-5, 3) = " + PositiveCounter.countPositive(-5, 3));
        System.out.println("countPositive(-5, 0) = " + PositiveCounter.countPositive(-5, 0));
    }
}
