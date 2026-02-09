
import java.util.Scanner;

public class sum{
    public static void main(String[] arg){
Scanner sc=new Scanner(System.in);
int a=sc.nextInt();
while(a>0){
    int n=a%10;
    a/=10;
    if(n/10==0){
        System.out.println(a);
    }

}
// int count=0;
// int sum=0;
// for(int i=3;i<=a;i++){
//     if(i%3==0){
//         sum+=i;
//     }
// }
// System.out.println(sum);
// while(a>0){
//     count++;
//     a/=10;
// }
// System.out.println(count);

    }
}