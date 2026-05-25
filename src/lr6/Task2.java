package lr6;

public class Task2 {

    static class MyClass {
        private static int number = 0;

        public static void showNumber() {
            System.out.println("Текущее значение: " + number);
            number++;
        }
    }

    public static void main(String[] args) {

        MyClass.showNumber();
        MyClass.showNumber();
        MyClass.showNumber();
    }
}