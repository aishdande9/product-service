package problems;

import java.util.HashMap;


public class NonRepeatingCharacter {
    public static void main(String[] args) {
        String str = "swiss";
        System.out.println(firstNonRepeatingChar(str));
    }

    public static Character firstNonRepeatingChar(String str) {
        HashMap<Character, Integer> map = new HashMap<>();

        for (Character i : str.toCharArray()) {
            if (map.containsKey(i)) {
                map.put(i, map.get(i) + 1);
            } else {
                map.put(i, 1);
            }
        }

        for (Character i : str.toCharArray()) {
            if (map.get(i) == 1) {
                return i;
            }
        }

        return null;
    }
}
