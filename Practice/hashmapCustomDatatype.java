package Practice;

import java.util.HashMap;

public class hashmapCustomDatatype {
    Integer  i ;
    String s;
    hashmapCustomDatatype(Integer i , String s){
        this.i = i;
        this.s = s;
        System.out.println(i +"  "+ s);
    }
        public static void main(String[] args) {
        hashmapCustomDatatype h1 =  new hashmapCustomDatatype(23,"Rajan");
        hashmapCustomDatatype h2 =  new hashmapCustomDatatype(24,"samy");
        hashmapCustomDatatype h3 =  new hashmapCustomDatatype(25,"venkat");
        hashmapCustomDatatype h4 =  new hashmapCustomDatatype(26,"prem");


        HashMap <Integer ,hashmapCustomDatatype> hash1 = new HashMap<>();
            hash1.put(1,h1);
            hash1.put(2,h2);
            hash1.put(3,h3);
            hash1.put(4,h4);

            System.out.println(hash1 +" "+ hash1.keySet());
              System.out.println(hash1.values());
            

    }
    
}
