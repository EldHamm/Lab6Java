package lr6;

public class Task8 {

    static class MyClass {

        public static double getAverage(int[] numbers) {

            int sum = 0;

            for (int number : numbers) {
                sum += number;
            }

            return (double) sum / numbers.length;
        }
    }

    public static void main(String[] args) {

        int[] array = {2, 4, 6, 8, 10};

        double average = MyClass.getAverage(array);

        System.out.println("Среднее значение: " + average);
    }
}