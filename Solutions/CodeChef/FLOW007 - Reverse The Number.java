// Problem: FLOW007 - Reverse The Number
// Link: https://www.codechef.com/practice/course/logical-problems/DIFF800/problems/FLOW007

import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		Scanner input=new Scanner(System.in);
		int t=input.nextInt();
		while(t-->0){
		    int n=input.nextInt();
		    int reverse=0;
		    while(n!=0){
		        int digit=n%10;
		        reverse=reverse*10+digit;
		        n=n/10;
		    }
		    System.out.println(reverse);
		}

	}
}
