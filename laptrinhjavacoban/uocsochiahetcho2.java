package codeptit.laptrinhjavacoban;

import java.util.Scanner;

public class uocsochiahetcho2 {
    public static void testcase(long N) {
        int num = 0;
        // long uocso = 1;
        // while (true) {
        //     if (N % uocso == 0 && uocso % 2 == 0) {
        //         num +=1;
        //     }
            
        // }
        if (N % 2 ==0) {
            num +=1;
        }

        for ( int i =2; i < (N/2) ; i +=2) {
            if (N % i == 0 && i % 2 ==0) {
                num += 1;
            }
        }
        System.out.println(num);
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        for (int i = 0; i < n; i++) {
            long N = scanner.nextInt();
            testcase(N);
        }
        scanner.close();
    }
}
 