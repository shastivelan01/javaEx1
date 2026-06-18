import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;


public class StreamExample {
    public static void main(String[] args) {
        

        List <Integer> num =  Arrays.asList(10,22,45,59,60,77,8);

        Stream <Integer>s1 =  num.stream();
        Stream <Integer>s2 =  s1.filter(n -> n%2==0);

        System.out.println(s2);
    

    }
    
}
