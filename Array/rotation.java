import java.util.*;
public class rotation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr;
        int n = sc.nextInt();
        arr = new int[n];
        for (int i = 0; i < 5; i++) {
            arr[i] = sc.nextInt();
        }
        int r = sc.nextInt();
        for (int i = 0; i < r; i++) {
            int temp = arr[n - 1];
            for (int j = n - 2; j >= 0; j--) {
                arr[j+1] = arr[j];
            }
            arr[0] = temp;
        }
        System.out.println(Arrays.toString(arr));
    }
}
