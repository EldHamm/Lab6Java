package timus;

import java.util.Scanner;

public class Task1264 {

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        long n = in.nextLong();
        long m = in.nextLong();

        System.out.println(n * (m + 1));

        in.close();
    }
}