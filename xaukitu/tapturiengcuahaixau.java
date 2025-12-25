package codeptit.xaukitu;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Scanner;
import java.util.Set;

public class tapturiengcuahaixau {
    public static void testcase(String str1, String str2) {
        String[] partsStr1 = str1.split(" ");
        String[] partsStr2 = str2.split(" ");
        ArrayList splitString1 = new ArrayList<>();
        ArrayList splitString2 = new ArrayList<>();
        ArrayList validString = new ArrayList<>();
        for(int i =0;i < partsStr1.length;i++) {
            splitString1.add(partsStr1[i]);
        }
        for(int i =0;i < partsStr2.length;i++) {
            splitString2.add(partsStr2[i]);
        }
        for (int i =0; i< splitString1.size() ;i++) {
            if (splitString2.contains(splitString1.get(i)) == false) {
                validString.add(splitString1.get(i));
            }
        }
        Set<Integer> set = new LinkedHashSet<>(validString);
        validString = new ArrayList<>(set);
        Collections.sort(validString);
        String finalString = "";
        for (int i =0; i< validString.size() ;i++) {
            finalString+= validString.get(i) + " ";
        }   
        finalString = finalString.trim();
        System.out.println(finalString);
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        scanner.nextLine();
        for (int i = 0; i <n; i++) {
            String str1 = scanner.nextLine();
            String str2 = scanner.nextLine();
            testcase(str1,str2);
        }
        scanner.close();
    }
}
