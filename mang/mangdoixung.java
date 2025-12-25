package codeptit.mang;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Scanner;

public class mangdoixung {
    public static void testcase(ArrayList arr) {
        for (int i =0; i < arr.size(); i++) {
            if (arr.get(i) != arr.get(arr.size()-1-i)) {
                System.out.println("NO");
                return;
            }
        }
        System.out.println("YES");
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        scanner.nextLine();
        for (int i = 0; i <n; i++) {
            int m = scanner.nextInt();
            ArrayList<Integer> arr = new ArrayList<Integer>();
            for (int k = 0; k<m; k++) {
                arr.add(scanner.nextInt());              
            }
            testcase(arr);
            
        }
        scanner.close();
    }
}
