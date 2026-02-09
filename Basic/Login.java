import java.util.Scanner;
public class Login{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String s1="Hello";
        String s2=sc.next();
        if(s1.equals(s2)){
            System.out.println("Correct");
        }
        else {
            System.out.println("Incorrect");
        }

    }
}