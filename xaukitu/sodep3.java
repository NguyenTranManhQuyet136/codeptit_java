package codeptit.xaukitu;

import java.util.Scanner;

public class sodep3 {
    public static void testcase(String str) {
        for(int i = 0; i <str.length(); i++) {
            int num = Integer.parseInt(Character.toString(str.charAt(i))); 
            for (int k = 2; k< num; k++){
                if (num % k == 0) {
                    System.out.println("NO");
                    return;
                }
            }
        }
        for (int i = 0; i < str.length(); i++) {
            StringBuilder reString1 = new StringBuilder(str); 
            StringBuilder reString2 = new StringBuilder(str).reverse(); 

            if (reString1.charAt(i) != reString2.charAt(i)) {
                System.out.println("NO");
                return;
            }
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

