import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

public class EnchancedFor {
    public static void main(String[] args) {
        
        List <Integer> num = Arrays.asList(1,2,4,6,78,90);
        

        Consumer <Integer> com = new Consumer<Integer>() {
            public void accept(Integer i ){
                System.out.println(i*2);
                 
            }
           
            
        };
        num.forEach(com);
    }
}
