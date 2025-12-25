package codeptit.laptrinhjavacoban;

import java.util.Scanner;

public class boisochunguocsochung {
    public static long uocsochunglonnhat(long a ,long b) {
        while (a % b != 0) {
            long c = a % b;
            a = b;
            b = c;

        } 
        return b;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();

        for (int i = 0; i < n;i++) {
            long a = scanner.nextInt();
            long b = scanner.nextInt();

            long UCLN = uocsochunglonnhat(a, b);
            long BCNN = (a*b) /uocsochunglonnhat(a, b);

            System.out.printf("%d %d",BCNN,UCLN);
            System.out.printf("\n");
        }

        scanner.close();
    }
}
