package lr6;

import java.util.Arrays;

public class Task6 {

    static class MyClass {

        public static int[] getArray(int[] array, int count) {

            if (count > array.length) {
                count = array.length;
            }

            int[] result = new int[count];

            for (int i = 0; i < count; i++) {
                result[i] = array[i];
            }

            return result;
        }
    }

    public static void main(String[] args) {

        int[] array = {1, 2, 3, 4, 5};

        int[] result1 = MyClass.getArray(array, 3);
        int[] result2 = MyClass.getArray(array, 10);

        System.out.println(Arrays.toString(result1));
        System.out.println(Arrays.toString(result2));
    }
}