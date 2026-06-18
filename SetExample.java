import java.util.HashSet;
import java.util.Set;

public class SetExample {
    public static void main(String[] args) {
        
        Set <Integer> num  = new HashSet<Integer>();

        num.add(5);
        
        num.add(6);
        
        num.add(89);
        
        num.add(85);
        
        num.add(55);
        num.add(5);

        System.out.println(num);
    }
    
}
