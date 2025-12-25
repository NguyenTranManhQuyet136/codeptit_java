package codeptit.laptrinhjavacoban;

import java.util.Scanner;

public class sokhonglienke {
    public static void testCase(long num){
        String numString = Long.toString(num);
        int sum = 0;
        for (int k = 0; k < numString.length(); k++ ){
            sum += Character.getNumericValue(numString.charAt(k));
        }
        if ( sum % 10 != 0 ) {
            System.out.println("NO");
            return;
        }
        for (int i = 1; i < numString.length(); i++) {
            int digit1 = Character.getNumericValue(numString.charAt(i-1));
            int digit2 = Character.getNumericValue((numString.charAt(i)));
            if (Math.abs(digit1 - digit2) != 2) {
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
