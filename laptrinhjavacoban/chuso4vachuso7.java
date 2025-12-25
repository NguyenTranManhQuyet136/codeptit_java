package codeptit.laptrinhjavacoban;

import java.util.Scanner;

public class chuso4vachuso7 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        String num = scanner.nextLine();
        int sum = 0;
        for (int i = 0; i < num.length(); i++) {
            if (num.charAt(i) == '4' || num.charAt(i) == '7') {
                sum += 1;
            }
        }
        if (sum == 4 || sum == 7) {
            System.out.println("YES");
        }else {
            System.out.println("NO");
        }
        scanner.close();
    }
}
