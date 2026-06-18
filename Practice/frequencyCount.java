package Practice;

import java.util.HashMap;

// import java.util.ArrayList;

public class frequencyCount {
    
 public static void main(String[] args) {
        String str = "I am the apple";
        char l[] = str.toCharArray();

        HashMap <Character , Integer>hash = new HashMap<>();
        
        for(int i = 0;i<l.length;i++){
            Boolean result = hash.containsKey(l[i]);
            if(result !=true){
            hash.put(l[i], 1);
            }
            else{
                int value = hash.get(l[i]);
                hash.put(l[i], value+1);
            }
        }
        System.out.println(hash+" ");
      
        
    }
}
