package Practice;

public class arrayduplicateEx1 {
    public static void main(String[] args) {
        
        int a[] = {2,4,5,6,8};
        int b[] = {3,2,5,8,7};
        int r[][]= new int[a.length][b.length];
        int sum = 0;

        for(int i=0;i<a.length-1;i++){
            for(int j = i;j<b.length-1;j++){
            r[i][j] += a[i]+ b[j] ;
            System.out.print(sum +" ");
            }
             System.out.println();
           
            
        }
         System.out.println();
        
    }
}
