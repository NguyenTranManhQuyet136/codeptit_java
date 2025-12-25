package codeptit.xaukitu;

import java.util.Scanner;

public class sodep2 {
    public static void testcase(String str) {
        for (int i = 0; i < str.length(); i++) {
            StringBuilder reString1 = new StringBuilder(str); 
            StringBuilder reString2 = new StringBuilder(str).reverse(); 

            if (reString1.charAt(i) != reString2.charAt(i)) {
                System.out.println("NO");
                return;
            }
        }
        int num1 = Integer.parseInt(Character.toString(str.charAt(0)));
        int num2 = Integer.parseInt(Character.toString(str.charAt(str.length()-1)));
        if (num1 != 8 || num2 != 8) {
            System.out.println("NO");
            return;
        }
        int sum = 0;
        for(int i = 0; i <str.length(); i++) {
            int num = Integer.parseInt(Character.toString(str.charAt(i))); 
            sum += num;
        }
        if (sum % 10 != 0) {
            System.out.println("NO");
            return;
        }
        System.out.println("YES");
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        scanner.nextLine();
        for (int i = 0; i <n; i++) {
            String str = scanner.nextLine();
            testcase(str);
        }
        scanner.close();
    }
}
