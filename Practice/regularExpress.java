package Practice;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class regularExpress {
    public static void main(String[] args) {
        
        String str = "Tamil is the oldest language Tamil";
        Pattern p = Pattern.compile("//s");
        Matcher m = p.matcher(str);
            while(m.find()){
                System.out.println(m.group()+ "  "+ m.start());
            }
    }
}
