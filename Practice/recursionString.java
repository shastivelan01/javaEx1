package Practice;

class recursionString {
    public static void main(String[] args) {

        String str = "I am Alone ";
        
        for(int i =0 ; i<str.length();i++){
           char reverse = str.charAt(((str.length()-1)-i));
            System.out.print(reverse);
        }
       
        
    }

 
    }
