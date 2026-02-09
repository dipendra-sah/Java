
// import java.util.Scanner;

// // import java.util.Scanner;
// public class arr1{
//     public static void main(String[] args){
//         int[] arr= {1,2,3,4,5};
//         for(int i=0;i<arr.length;i++){
//             System.out.println(arr[i]);
//         }
//     }
// }
// import java.util.Scanner;
// public class arr1{
//     public static void main(String[] args){
//         Scanner sc=new Scanner(System.in);
//         int n=sc.nextInt();
//         int[] arr=new int[n];
//         for(int i=0; i<arr.length; i++) {
//             arr[i] = sc.nextInt();
//         }
//         for(int i=0;i<arr.length;i++){
//             System.out.println(arr[i]);
//         }
//     }
// }
// import java.util.Scanner;
// public class arr1{
// public static void main(String[] args){
//     Scanner sc=new Scanner(System.in);
//     int n=sc.nextInt();
//     int[] arr=new int[n];
//     for(int i=0;i<arr.length;i++){
//         arr[i]=sc.nextInt();
//     }
//     for(int i=arr.length-1;i>=0;i--){
//         System.out.println(arr[i]);
//     }

// }
// }

// import java.util.Scanner;
// public class arr1{
// public static void main(String[] args){
//     Scanner sc=new Scanner(System.in);
//     int n=sc.nextInt();
//     int[] arr=new int[n];
//     for(int i=0;i<arr.length;i++){
//         arr[i]=sc.nextInt();
//     }
//     int sum=0;
//     for(int i=0;i<arr.length;i++){
//         sum+= arr[i];
//     }
//     int avg=sum/arr.length;
//     System.out.println(sum);
//     System.out.println(avg);
// }
// }

// import java.util.Scanner;
// public class arr1{
// public static void main(String[] args){
//     Scanner sc=new Scanner(System.in);
//     int n=sc.nextInt();
//     int[] arr=new int[n];
//     for(int i=0;i<arr.length;i++){
//         arr[i]=sc.nextInt();
//     }
//     int evencount=0;
//     int oddcount=0;
//     for(int i=0;i<arr.length;i++){
//         if(arr[i]%2==0){
//             evencount++;
//         }
//         else{
//             oddcount++;
//         }
//     }
//     System.out.println(evencount);
//     System.out.println(oddcount);
// }
// }

import java.util.Scanner;
public class arr1{
public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    int n=sc.nextInt();
    int[] arr=new int[n];
    for(int i=0;i<arr.length;i++){
        arr[i]=sc.nextInt();
    }
    int max=arr[0];
    for(int i=0;i<arr.length;i++){
        if(arr[i]>max){
            max=arr[i];
        }
    }
    System.out.println(max);
}
}