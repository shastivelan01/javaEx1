package Practice;

public class arrMultiple {
    public static void main(String[] args) {
        int[][] a = {{1,2,3,4},{6,7,8,6},{4,5,6,7}}; 

         int[][] b = {{1,2},{3,4},{6,7},{8,6}}; 

         int rowA = a.length;
         int columnArowB = a[0].length;
         int columnB = b[0].length; 

         int result[][] = new int[rowA][columnB];

         for(int i =0;i<rowA;i++){
            for(int j=0;j<columnB;j++){
                for(int k=0;k<columnArowB;k++){
                    result[i][j] += a[i][k] * b[k][j];
                   
                }
                 System.out.print(result[i][j]+" "); 
            }
            System.out.println();
         }
    }
    
}
