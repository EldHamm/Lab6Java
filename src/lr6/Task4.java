package lr6;

public class Task4 {

    static class MyClass {

        public static int doubleFactorial(int n) {

            int result = 1;

            for (int i = n; i > 0; i -= 2) {
                result *= i;
            }

            return result;
        }
    }

    public static void main(String[] args) {

        System.out.println("6!! = " +
                MyClass.doubleFactorial(6));

        System.out.println("5!! = " +
                MyClass.doubleFactorial(5));

        System.out.println("8!! = " +
                MyClass.doubleFactorial(8));
    }
}