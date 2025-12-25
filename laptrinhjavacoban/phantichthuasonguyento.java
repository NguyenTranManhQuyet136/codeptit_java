package codeptit.laptrinhjavacoban;
import java.util.*;

public class phantichthuasonguyento {
    public static void testcase(long num,int k) {
        ArrayList arr = new ArrayList();
        
        for(int i = 2; i < Math.sqrt(num); i++) {
            if ( num % i != 0) {
                continue;
            }
            int appear = 0;
            while (num % i == 0) {
                num = num / i;
                appear += 1;
            }
            arr.add(i);
            arr.add(appear);
        }
        if (num > 2) {
            arr.add(num);
            arr.add(1);
        }
        String finalAns = "Test " + k +':';
        for(int i =0; i < arr.size(); i+=2) {
            finalAns +=( " " + arr.get(i) + "(" + arr.get(i+1) + ")");
        } 
        System.out.println(finalAns);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        for (int k =1; k <= n; k++) {
            long num = scanner.nextLong();
            testcase(num,k);
        }
    }
}
