package Practice;

public class transposeMatrix {
    public static void main(String[] args) {
        int[][] a = {{12,45,77,9},{34,56,8,8},{35,53,25,7}};
        int[][] b = {{1,2,3},{4,5,6},{6,7,8},{5,6,7}};
        int rowA = a.length;
        int columB = b[0].length;
        int sum[][] = new  int[rowA][columB];
        int transpose[][] = new int[columB][rowA];
        for(int i =0;i<rowA;i++){
            for(int j=0;j<columB;j++){
                sum[i][j] += a[i][j] + b[i][j];
                System.out.print(sum[i][j]+" ");

               }
               System.out.println();
        }

        System.out.println("Transpose array");

        for(int i=0;i<rowA;i++){
            for(int j=0;j<columB;j++){
                transpose[j][i] = sum[j][i];
                System.out.print(transpose[j][i]+" ");
            }
            System.out.println();
        }

    }
    
}
