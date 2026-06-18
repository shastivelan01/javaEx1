package Practice;

import java.util.*;

class linkedHashMap{

    public static void main(String[] args) {

        String str = "helloe";
        System.out.println(nonRepeat(str));
    }


    public static Character nonRepeat(String str){

        Map<Character, Integer> map = new LinkedHashMap<>();

        for(char ch : str.toCharArray()){
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        for(Map.Entry<Character, Integer> entry : map.entrySet()){
            if(entry.getValue() == 1){
                return entry.getKey();
            }
        }

        return null;
    }

};


