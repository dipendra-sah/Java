public class SpirallyTraverse{
    public static void main(String[] args){
        int[][] arr= {{1,2,3,4},{12,13,14,5},{11,16,15,6},{10,9,8,7}};
        int t=0;
        int b=3;
        int l=0;
        int r=3;
        while(t<=b && l<=r){
            for(int i=l;i<=r;i++){
            System.out.println(arr[t][i]+" ");
            }
            t++;
            for(int i=t;i<=b;i++){
            System.out.println(arr[i][r]+" ");
            }
            r--;
            if(t<=b){
            for(int i=r;i>=l;i--){
            System.out.println(arr[b][i]+" ");
            }
            b--;
            }
            if(l<=r){
            for(int i=b;i>=t;i--){
            System.out.println(arr[i][l]+" ");
            }
            l++;
            }
        }
    }
}