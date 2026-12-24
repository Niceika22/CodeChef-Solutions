// Problem: FLOW006 - Sum of Digits
// Link: https://www.codechef.com/practice/course/basic-math/BASICMATH/problems/FLOW006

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
		    int sum=0;
		    while(n!=0){
		        int lastdigit=n%10;
		        sum=sum+lastdigit;
		        n=n/10;
		    }
		    System.out.println(sum);
		}

	}
}
