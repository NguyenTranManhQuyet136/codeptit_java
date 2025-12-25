package codeptit.vaorafile;
import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;

public class tinhtong {
    public static void main(String[] args) {
        File file = new File("DATA.in");
        long tong = 0;
        try {
            Scanner scanner = new Scanner(file);
            
            while (scanner.hasNext()) {
                try {
                    String t = scanner.next();
                    tong += Integer.parseInt(t);
                } catch (NumberFormatException e) {
                }
            }
            System.out.println(tong);
            scanner.close();
        } catch (FileNotFoundException exception) {
            System.out.println(exception); 
        }
    }
}
