package problems;

import java.util.Arrays;

public class HashMapUsingAnagrams {
    public static void main(String[] args) {
        System.out.println(isAnagram("listen","silent"));
    }

    public static boolean isAnagram(String first, String second){
   char[] c = first.toCharArray();
   char[] s = second.toCharArray();
   Arrays.sort(c);
   Arrays.sort(s);
if(Arrays.equals(c,s)){
    return true;
}

        return false;
       }
    }

