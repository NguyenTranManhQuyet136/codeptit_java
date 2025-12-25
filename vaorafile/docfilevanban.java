package codeptit.vaorafile;
import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;

public class docfilevanban {
    public static void main(String[] args) {
        File file = new File("DATA.in");

        try {
            Scanner scanner = new Scanner(file);

            while (scanner.hasNext()) {
                System.out.println(scanner.nextLine());
            }

            scanner.close();
        } catch (FileNotFoundException e) {
            System.out.println(e);
        }

    }
}
