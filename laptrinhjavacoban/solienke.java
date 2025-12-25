package codeptit.laptrinhjavacoban;
import java.util.*;

public class solienke {
    public static void testcase(long num) {
        String numString = Long.toString(num);
        for (int i = 1; i < numString.length(); i++) {
            int digit1 = Character.getNumericValue(numString.charAt(i-1));
            int digit2 = Character.getNumericValue((numString.charAt(i)));
            if (Math.abs(digit1 - digit2) != 1) {
                System.out.println("NO");
                return;
            }
        }
        System.out.println("YES");
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();

        for (int i =0; i < n; i++) {
            long num = scanner.nextLong();
            testcase(num);
        }
        scanner.close();
    }
}
