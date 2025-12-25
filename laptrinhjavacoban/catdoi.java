package codeptit.laptrinhjavacoban;

import java.util.Scanner;

public class catdoi {
    public static boolean kiemtra0(StringBuilder num) {
        for ( int i =0; i < num.length(); i++) {
            if (num.charAt(i) != '0'){
                return true;
            }
        }
        return false;
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        scanner.nextLine();
        for (int k = 0; k < n; k++) {
            StringBuilder num = new StringBuilder(scanner.nextLine());
            boolean condition = true;
            for (int i = 0; i < num.length(); i++) {
                if ((num.charAt(i) == '0') || (num.charAt(i) == '1') || (num.charAt(i) == '8') || (num.charAt(i) == '9')){
                    if (num.charAt(i) == '0') {
                        continue;
                    } else if (num.charAt(i) == '1') {
                        continue;
                    } else if (num.charAt(i) == '8') {
                        num.setCharAt(i, '0');
                    } else if (num.charAt(i) == '9') {
                        num.setCharAt(i, '0');
                    }
                } else {
                    System.out.println("INVALID");
                    condition = false;
                    break;
                }
            }
            if (condition == true) {
                if (kiemtra0(num) == true) {
                    long numInt = Long.parseLong(num.toString());
                    String numString = Long.toString(numInt);

                    System.out.println(numString);

                } else {
                    System.out.println("INVALID");
                }
            }
            
        }

        scanner.close();


        
         
    }
}
