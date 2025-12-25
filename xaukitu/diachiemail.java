package codeptit.xaukitu;

import java.util.ArrayList;
import java.util.Scanner;

public class diachiemail {
    public static void testcase(String name, ArrayList FullName){
        name = name.trim().toLowerCase();
        StringBuilder str = new StringBuilder(name);
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == ' ' && str.charAt(i-1) == str.charAt(i)){
                str.deleteCharAt(i);
                i--;
            }
        }
        String[] arr = str.toString().split(" ");
        String strFinally = "";
        strFinally += arr[arr.length -1];
        for (int i =0; i < arr.length-1;i++) {
            strFinally += arr[i].charAt(0);
        }
        String strTemp = strFinally; 
        if(FullName.contains(strFinally) == false) {
            System.out.println(strFinally + "@ptit.edu.vn");
        }else {
            int num = 1;
            for (int i = 0; i < FullName.size(); i++){
                if (FullName.get(i).equals(strTemp)){
                    num += 1;
                }
            }
            String number = Integer.toString(num);
            System.out.println(strTemp+number+"@ptit.edu.vn");
        }
        FullName.add(strTemp);
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> FullName = new ArrayList<String>();
        int n = scanner.nextInt();
        scanner.nextLine();
        for (int i = 0; i<n; i++) {
            String name = scanner.nextLine();
            testcase(name,FullName);
        }
        scanner.close();
    }
}
