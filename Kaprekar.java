import java.util.Scanner;
public class Kaprekar{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n= sc.nextInt();
        int sq=n*n;
        String sqr=String.valueOf(sq);
        int len=sqr.length();
        int right=Integer.parseInt(sqr.substring(len/2));
        int left=Integer.parseInt(sqr.substring(0,len/2));
        if(left+right==n){
            System.out.println(n +" is kaprekar: ");
        }
        else{
            System.out.println(n+" is not kaprekar:");
        }


    }
}