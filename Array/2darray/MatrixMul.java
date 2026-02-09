public class MatrixMul{
    public static void main(String[] args){
        int[][] arr1 ={{1,2,3,4},{5,6,7,8},{1,2,3,4},{5,6,7,8}};
        int[][] arr2 ={{1,2,3,4},{4,5,6,7},{5,4,3,2},{7,8,8,9}};
        int[][] result=new int[4][4];
        for(int i=0;i<4;i++){
            for(int j=0;j<4;j++){
                int sum=0;
                for(int k=0;k<4;k++){
                    sum+=arr1[i][k]*arr2[k][j];
                }
                result[i][j]=sum;
            }
        }
        System.out.println("Result Matrix");
        for(int i=0;i<4;i++){
            for(int j=0;j<4;j++){
                System.out.print(result[i][j]+" ");
            }
            System.out.println();
        }
    }
}