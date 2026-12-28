package java_preperation;

import java.util.Arrays;

public class Reverse_array {

    public static void main(String[] args) {

        int[] arr = {10, 20, 30, 40, 50};

        int a = 0;
        int b = arr.length - 1;

        while (a < b) {

            int temp = arr[a];

            arr[a] = arr[b];
            arr[b] = temp;

            a++;
            b--;
        }

        System.out.println(Arrays.toString(arr));
    }
}