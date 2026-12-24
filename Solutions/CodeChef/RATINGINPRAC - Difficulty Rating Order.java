// Problem: RATINGINPRAC - Difficulty Rating Order
// Link: https://www.codechef.com/practice/course/arrays/ARRAYS/problems/RATINGINPRAC

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();

        while (t-- > 0) {
            int n = scanner.nextInt();
            int[] d = new int[n];
            
            for (int i = 0; i < n; i++) {
                d[i] = scanner.nextInt();
            }
            
            boolean result=true;
            for(int i=0;i<d.length-1;i++){
                if(d[i]>d[i+1]){
                    result=false;
                    break;
                }
            }
            if(result==true){
                System.out.println("YES");
            }else{
                System.out.println("NO");
            }
        }
    }
}
