import java.util.HashMap;
import java.util.Map;

public class MapExample {

    public static void main(String[] args) {
        Map<String, Integer> values = new HashMap<>();

        values.put("ravi", 78);
        values.put("anil", 90);
        values.put("HariTeja", 98);
        values.put("Thirnath", 70);
        values.put("Jagan", 78);

        values.notify();

        System.out.println(values);
        

        
    

    }

}