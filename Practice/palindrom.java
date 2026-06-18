package Practice;

public class palindrom {
    public static void main(String[] args) {
        String str = "wqerehafkjah";
        System.out.println(pal(str.toLowerCase()));
    }
    public static Boolean pal(String str){
        int start = 0;
        int end = str.length()-1;
        
        while(start < end){
            if(!Character.isAlphabetic(start)){
                start++;
            }
            else if(!Character.isAlphabetic(start)){
                end --;
            }
            else if(str.charAt(start) != str.charAt(end)){
                return false;
            }
            else {
                start++;
                end--;
            }
        }
        
     return true;   
    }
}
