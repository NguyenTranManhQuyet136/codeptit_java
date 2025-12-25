package codeptit.mang;
import java.util.*;

public class giaocuahaidayso {
    public static void testcase(ArrayList arrN,ArrayList arrM){
        HashSet setArrN = new HashSet<>(arrN);
        HashSet setArrM = new HashSet<>(arrM);
        ArrayList arrayN = new ArrayList<>(setArrN);
        ArrayList arrayM = new ArrayList<>(setArrM);
        ArrayList cross = new ArrayList<>();
        for (int i = 0; i < arrN.size(); i++) {
            if (arrM.contains(arrN.get(i)) == true){
                cross.add(arrN.get(i));
            }
        }
        HashSet setCross = new HashSet<>(cross);
        ArrayList a = new ArrayList<>(setCross);
        String str = "";
        for ( int i =0; i< a.size(); i++) {
            str += a.get(i) + " ";
        }
        System.out.println(str.trim());
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int m = scanner.nextInt();
        ArrayList<Integer> arrN = new ArrayList<Integer>();
        ArrayList<Integer> arrM = new ArrayList<Integer>();
        for(int i =0; i < n; i++) {
            arrN.add(scanner.nextInt());
        }
        for(int i =0; i < m; i++) {
            arrM.add(scanner.nextInt());
        }
        testcase(arrN,arrM);
        scanner.close();
    }
}
