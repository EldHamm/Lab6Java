package lr6;

import java.util.Arrays;

public class Task7 {

    static class MyClass {

        public static int[] getCodes(char[] symbols) {

            int[] codes = new int[symbols.length];

            for (int i = 0; i < symbols.length; i++) {
                codes[i] = symbols[i];
            }

            return codes;
        }
    }

    public static void main(String[] args) {

        char[] symbols = {'A', 'B', 'C', 'Я'};

        int[] result = MyClass.getCodes(symbols);

        System.out.println(Arrays.toString(result));
    }
}