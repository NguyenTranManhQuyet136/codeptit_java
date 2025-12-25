package codeptit.laptrinhjavacoban;
import java.util.*;

public class sotamphan {
    public static void testCase(long num) {
        String numString = Long.toString(num);
        for (int i = 0; i < numString.length(); i++) {
            char digit = numString.charAt(i);
            if (digit != '0' && digit != '1' && digit != '2') {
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
            testCase(num);
        }
        scanner.close();
        

    }
}
