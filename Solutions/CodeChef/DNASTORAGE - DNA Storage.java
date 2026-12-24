// Problem: DNASTORAGE - DNA Storage
// Link: https://www.codechef.com/practice/course/strings/STRINGS/problems/DNASTORAGE

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();

        while (t-- > 0) {
            int n = scanner.nextInt();
            String s = scanner.next();
            String result="";
            // Your code goes here
            for(int i=0;i<s.length();i+=2){
                
                String pair=s.substring(i,i+2);
                if(pair.equals("00")){
                    result+="A";
                }else if(pair.equals("01")){
                    result+="T";
                }else if(pair.equals("10")){
                    result+="C";
                }else{
                    result+="G";
                }
            }
            System.out.println(result);
        }
    }
}
