package problems;


import java.util.HashMap;

public class AreAnagrams {
    public static void main(String[] args) {
        String first = "Listen";
        String second = "silent";
        System.out.println(isAnagram(first, second));
    }

    public static boolean isAnagram(String first, String second) {
        HashMap<Character, Integer> map = new HashMap<>();
        if(first.length() != second.length()){
            return false;
        }
        for (Character c : first.toLowerCase().replace(" ","").toCharArray()) {
            if (map.containsKey(c)) {//l=1
                map.put(c, map.get(c) + 1);
            } else {
                map.put(c, 1);
            }

        }

        for (Character ch : second.toLowerCase().replace(" ","").toCharArray()) {
            if (!map.containsKey(ch) || map.get(ch) == 0) {
                return false;
            }
            map.put(ch,map.get(ch)-1);
        }
        return true;
    }
}
