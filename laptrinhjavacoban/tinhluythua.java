package codeptit.laptrinhjavacoban;

import java.util.Scanner;

public class tinhluythua {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        long luythua = 1;
        int a = scanner.nextInt();
        int b = scanner.nextInt();
        for (int i = 1; i <= b; i++) {
            luythua = luythua * a;
        }
        System.out.println(luythua);
    }
}
