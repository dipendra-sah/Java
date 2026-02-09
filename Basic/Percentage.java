import java.util.Scanner;
public class Percentage{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter marks of Science: ");
        int science=sc.nextInt();
        System.out.println("Enter marks of computer: ");
        int computer=sc.nextInt();
        System.out.println("Enter marks of social: ");
        int social=sc.nextInt();
        System.out.println("Enter marks of maths");
        int maths=sc.nextInt();
        System.out.println("Enter marks of english: ");
        int english=sc.nextInt();
        int sum=science+computer+social+maths+english;
        float percentage=(float)sum/500*100;
        System.out.println(sum);
        System.out.println(percentage);

        if(percentage>=75){
            System.out.println("Distinction");
        }
        else if(percentage>=60){
            System.out.println("First Division");
        }
        else if(percentage>=50){
            System.out.println("Second Division ");
        }
        else {
            System.out.println("Fail");
        }
    }
}