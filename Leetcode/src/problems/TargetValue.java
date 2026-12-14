package problems;

import java.util.Arrays;
import java.util.HashMap;

public class TargetValue {
    public static void main(String[] args) {
        int[] numbers = {2, 7, 11, 15};
        int target = 9;
        System.out.println(Arrays.toString(twoSum(numbers, target)));
    }

    public static int[] twoSum(int[] numbers, int target) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < numbers.length; i++) {
            int compliment = target-numbers[i];
            if(map.containsKey(compliment)) {//if map contains 7 then only save 7 else save 2
                return new int[]{map.get(compliment),i};
            }else{
                map.put(numbers[i],i);


            }
        }
        return new int[]{};
    }
}

