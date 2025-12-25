package codeptit.vaorafile;

import java.util.*;
import java.io.*;

public class sokhacnhautrongfile1 {
    public static void main(String[] args) {
        File file = new File("DATA.in");

        try {
            ArrayList<Integer> arrNumber = new ArrayList<>();
            Scanner scanner = new Scanner(file);
            while (scanner.hasNext()) {
                arrNumber.add(Integer.parseInt(scanner.next()));
            }
            ArrayList<Integer> arrUniqueNumber = new ArrayList<>(new HashSet<>(arrNumber));

            for (Integer num : arrUniqueNumber) {
                int count = 0;

                for (Integer x : arrNumber) {
                    if (num == x) {
                        count += 1;
                    }
                }
                System.out.println(num + " " + count);
            }
            scanner.close();
        } catch (FileNotFoundException e) {

        }

    }
}
