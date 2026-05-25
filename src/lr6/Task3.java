package lr6;

public class Task3 {

    static class Numbers {

        public static int getMax(int... numbers) {
            int max = numbers[0];

            for (int number : numbers) {
                if (number > max) {
                    max = number;
                }
            }

            return max;
        }

        public static int getMin(int... numbers) {
            int min = numbers[0];

            for (int number : numbers) {
                if (number < min) {
                    min = number;
                }
            }

            return min;
        }

        public static double getAverage(int... numbers) {
            int sum = 0;

            for (int number : numbers) {
                sum += number;
            }

            return (double) sum / numbers.length;
        }
    }

    public static void main(String[] args) {

        System.out.println("Максимум: " +
                Numbers.getMax(3, 7, 1, 9, 4));

        System.out.println("Минимум: " +
                Numbers.getMin(3, 7, 1, 9, 4));

        System.out.println("Среднее: " +
                Numbers.getAverage(3, 7, 1, 9, 4));
    }
}