// Problem: ONEFULPAIRS - Oneful Pairs
// Link: https://www.codechef.com/practice/course/java/PJA03/problems/ONEFULPAIRS

import java.util.*;
import java.lang.*;
import java.io.*;


class Codechef
{
	public static void main (String[] args)
	{
		Scanner sc = new Scanner(System.in);
		int a = sc.nextInt();
		int b = sc.nextInt();
		int c=a*b;
		int d=a+b;
		int result=c+d;
		if(result==111){
		    System.out.println("Yes");
		}else{
		    System.out.println("No");
		}
		
	}
}
