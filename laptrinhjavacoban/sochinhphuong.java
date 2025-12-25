package codeptit.laptrinhjavacoban;

import java.util.Scanner;

public class sochinhphuong {
    public static void testCase(long num){
        for (int i = 0; i < Math.abs(num); i++) {
            if (i*i == num) {
                System.out.println("YES");
                return;
            }
        }
        System.out.println("NO");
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
