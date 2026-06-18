package Practice;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class hashmapex1 {
    public static void main(String[] args) {
        Map <Integer , String> map = new HashMap<>();
        map.put(1,"rajan");
        map.put(2,"thambi");
        map.put(3,"semthil");
        map.put(4,"guna");
        map.put(5,"velu");

        List <Integer> list = new ArrayList<>();

        for (Integer key: map.keySet()){
            list.add(key);
        }
        System.out.println(list);


        List <String> str = new ArrayList<>();

        for(String item: map.values()){
            str.add(item);
        }
        System.out.println(str);

        List <Map.Entry<Integer,String>> entry = new ArrayList<>();

        for(Map.Entry<Integer,String>value :map.entrySet()){
            entry.add(value);
        }
        System.out.println(entry);

    }
    
}
