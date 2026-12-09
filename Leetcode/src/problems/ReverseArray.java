package problems;

import java.util.Arrays;

public class ReverseArray {
    public static void main(String[] args) {
        int[] numbers = {2, 5, 8};
//
//        int left = 0;
//        int right = numbers.length - 1;
//        while (left < right) {
//            int temp = numbers[left];
//            numbers[left] = numbers[right];
//            numbers[right] = temp;
//
//            left++;
//            right--;
//
//        }
//        System.out.println(Arrays.toString(numbers));


        int[] result = new int[numbers.length];
int j=0;
        for (int i = numbers.length - 1; i >= 0; i--) {



            result[j] = numbers[i];
            j++;

        }

        System.out.println(Arrays.toString(result));
    }
}





