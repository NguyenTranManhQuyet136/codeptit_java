package codeptit.laptrinhjavacoban;

import java.util.Scanner;

public class songuyento {

    public static String kiemtranguyento(int num) {
        for (int i = 2; i< num; i++) {
            if (num % i == 0) {
                return "NO";      
            }
        }
        return "YES";
    }
    public static void main(String[] args) {
        Scanner scanner =new Scanner(System.in);

        int n = scanner.nextInt();
        for ( int i =0; i < n; i++) {
            
            int num = scanner.nextInt();
            System.out.println(kiemtranguyento(num));
        }

        scanner.close();
    }
}
 