package codeptit.laptrinhjavacoban;

import java.util.Scanner;

public class tinhtongnsonguyenduongdautien {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        for (int i = 0; i < n; i++) {
            long N = scanner.nextInt();
            long sum = (N *(N+1)) /2;
            System.out.println(sum);
        }
        scanner.close();
    }
}
