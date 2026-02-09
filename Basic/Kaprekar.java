
public class Kaprekar {

    public static void main(String[] args) {
        int number=46;
        int square = number * number;
        String sq = String.valueOf(square);
        int len = sq.length();
        int right = Integer.parseInt(sq.substring(len / 2));
        int left = Integer.parseInt(sq.substring(0, len / 2));
        if (left + right == number) {
            System.out.println(number + " is a kaprekar number ");
        } else {
            System.out.println(number + " is not a kaprekar number ");

        }
    }
}
