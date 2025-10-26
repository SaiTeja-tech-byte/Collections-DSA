package intermediateProblem;
public class happyNumbers {
   public class HappyNumber {

    public static boolean isHappy(int n) {
        while (n > 9) {
            n = getNext(n);
        }
        return n == 1 || n == 7;
    }

    private static int getNext(int n) {
        int sum = 0;
        while (n > 0) {
            int d = n % 10;
            sum += d * d;
            n /= 10;
        }
        return sum;
    }

    public static void main(String[] args) {
       // int num1 = 19;  // Happy
        int num2 = 20;  // Not Happy
        int num3 = 7;   // Happy
        int num4 = 4;   // Not Happy

      //  System.out.println(num1 + " -> " + isHappy(num1));
        System.out.println(num2 + " -> " + isHappy(num2));
        System.out.println(num3 + " -> " + isHappy(num3));
        System.out.println(num4 + " -> " + isHappy(num4));
    }
}

}
