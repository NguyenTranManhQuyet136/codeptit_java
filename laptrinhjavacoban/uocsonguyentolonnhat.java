package codeptit.laptrinhjavacoban;

import java.util.*;

public class uocsonguyentolonnhat {
    public static boolean kiemtranguyento(int num) {
        if (num < 2 || (num % 2 == 0  && num > 2)) {
            return false;
        }
        for (int i = 3; i * i <= num; i += 2) {
            if ( num % i == 0) {
                return false;
            } 
        }
        return true;
    }

    

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        for (int k = 0; k < n; k++) {
            long num = scanner.nextLong();
            long maxPrime = 0;
            for (long i = 2; i <= Math.sqrt(num); i++) {
                while (num % i == 0) {
                    maxPrime = num;
                    num = num/i;
                };
            }
            if (num > 2 ) {
                maxPrime = num;
            }
            System.out.println(maxPrime);
            
            
            
        }
        scanner.close(); 
    }
}
