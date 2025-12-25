package codeptit.xaukitu;

import java.util.Scanner;

public class chuanhoaxauhoten2 {
    public static void testcase(String str1) {
        String stringadd = str1.trim();
        StringBuilder strBuilder = new StringBuilder(stringadd);
        for (int i =1; i < strBuilder.length(); i++) {
            if (strBuilder.charAt(i) == strBuilder.charAt(i-1) && strBuilder.charAt(i-1) == ' '){
                strBuilder.deleteCharAt(i-1);
                i--;
            }
        }
        String str = strBuilder.toString();
        String[] arr = str.split(" ");
        for( int i =0; i< arr.length; i++) {
            arr[i] = arr[i].toLowerCase();
            arr[i] = arr[i].substring(0,1).toUpperCase() + arr[i].substring(1);
        }
        arr[0] = arr[0].toUpperCase();
        String finalString = "";
        for( int i =1; i< arr.length; i++) {
            finalString += (arr[i] + " ");
        }
        finalString = finalString.trim();
        finalString += ", ";
        finalString += arr[0];
        String fString = finalString.trim();
        System.out.println(fString);
        
        
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        scanner.nextLine();
        for (int i = 0; i <n; i++) {
            String str = scanner.nextLine();
            testcase(str);
        }
        scanner.close();
    }
}

