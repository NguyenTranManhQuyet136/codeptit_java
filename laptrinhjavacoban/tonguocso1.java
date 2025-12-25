package codeptit.laptrinhjavacoban;

import java.util.ArrayList;
import java.util.Scanner;

public class tonguocso1 {
    public static boolean nguyento(int  a) {
        if (a == 2) {
            return true;
        }
        for ( int i = 2; i <= (int)(Math.sqrt(a))+1; i ++) {
            if ( a % i == 0) {
                return false;
            }
        }  
        return true;
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();

        int sum = 0;

        for ( int i = 0 ; i < n; i ++) {
            int N = scanner.nextInt();
            ArrayList num = new ArrayList();
            if ( nguyento(N) ==true) {
                num.add(1);
                num.add(N);
            } else {
                for (int k=2;k < N; k++) {
                    if (nguyento(k) == true && N % k == 0) {
                        num.add(k);
                        N = N / k;
                    }
            }
            }
        }
    }
}
