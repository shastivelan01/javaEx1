package Practice;

public class subString {
    public static void main(String[] args) {
        String str1 = "helloworldiamdanger";
        String str2 = "iamdanger";
        System.out.println(subS(str1,str2));
    }

    public static int subS(String str1,String str2){
        int len1 = str1.length();
        int len2 = str2.length();
        if(len2>len1) return -1;

        for(int i=0;i<=len1-len2;i++){
            int j=0;
            for( j=0;j<len2;j++){
                if(str1.charAt(i+j)!=str2.charAt(j)){
                    break;
                }
            }
            if(j==len2){
                return i;
            }
        }
        return -1;
    }
}
