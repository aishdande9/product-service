package problems;

public class LargestArrayValue {
    public static void main(String[] args) {
        int[] numbers = {4,12,-2,7};

        System.out.println(largestNumber(numbers));
    }

    public static int largestNumber(int[] numbers){
        int largest = numbers[0];
        for(int i=0;i<numbers.length;i++){
            if(numbers[i]>largest){
                largest=numbers[i];
            }
        }

        return largest;

    }
}
