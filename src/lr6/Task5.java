package lr6;

public class Task5 {

    static class MyClass {

        public static int sumSquares(int n) {

            int sum = 0;

            for (int i = 1; i <= n; i++) {
                sum += i * i;
            }

            return sum;
        }
    }

    public static void main(String[] args) {

        System.out.println("Сумма квадратов до 3: " +
                MyClass.sumSquares(3));

        System.out.println("Сумма квадратов до 5: " +
                MyClass.sumSquares(5));

        System.out.println("Сумма квадратов до 10: " +
                MyClass.sumSquares(10));
    }
}