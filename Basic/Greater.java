import java.util.Scanner;
public class Greater{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n1=sc.nextInt();
        int n2=sc.nextInt();
        int n3=sc.nextInt();
        int greater=(n1>n2 && n1>n3)?n1:(n2>n1 && n2>n3)?n2:n3;
        System.out.println(greater+ " is greater number ");
    }
}