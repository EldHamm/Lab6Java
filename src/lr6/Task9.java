package lr6;

import java.util.Arrays;

public class Task9 {

    static class MyClass {

        public static void reverseArray(char[] symbols) {

            int left = 0;
            int right = symbols.length - 1;

            while (left < right) {

                char temp = symbols[left];
                symbols[left] = symbols[right];
                symbols[right] = temp;

                left++;
                right--;
            }
        }
    }

    public static void main(String[] args) {

        char[] array = {'J', 'a', 'v', 'a'};

        System.out.println("До:");
        System.out.println(Arrays.toString(array));

        MyClass.reverseArray(array);

        System.out.println("После:");
        System.out.println(Arrays.toString(array));
    }
}