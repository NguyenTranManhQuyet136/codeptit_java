package codeptit.laptrinhjavacoban;

import java.util.Scanner;

public class giaiphuongtrinhbacnhat {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int a = scanner.nextInt();
        int b = scanner.nextInt();

        if (a==0 && b!=0 == true) {
            System.out.println("VN");
        } else if (a == 0 && b== 0) {
            System.out.println("VSN");
        } else {
            float x = -(float)b/a;
            System.out.printf("%.2f",x);
        }
        scanner.close();
    }
}
