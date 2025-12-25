package codeptit.laptrinhjavacoban;

import java.util.Scanner;

public class tonggiaithua {

    public static long giaithua(long num) {
        long giaithua = 1;
        for (long i =1; i<= num;i++) {
            giaithua *= i;
        }
        return giaithua;
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        if ( n < 0) {
            System.out.println(0);
        }else{
            long sum = 0;
            for ( long i = 1; i <= n;i++){
                sum += giaithua(i);
            }
            System.out.println(sum);
        }
        

        scanner.close();
    }
}
