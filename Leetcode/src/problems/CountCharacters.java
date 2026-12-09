package problems;

import java.util.HashMap;

public class CountCharacters {
    public static void main(String[] args) {
        String name = "java";
        HashMap<Character,Integer> map = new HashMap<>();
        for(Character i:name.toLowerCase().toCharArray()){
            if(map.containsKey(i)){
                map.put(i, map.get(i)+1);
            }else{
                map.put(i,1);
            }
        }

        System.out.println(map);
    }
}
