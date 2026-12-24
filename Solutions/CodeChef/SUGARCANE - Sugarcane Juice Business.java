// Problem: SUGARCANE - Sugarcane Juice Business
// Link: https://www.codechef.com/practice/course/logical-problems/DIFF800/problems/SUGARCANE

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
		    int c=50*n;
		    int d=(10*n)+(10*n)+(15*n);
		    System.out.println(c-d);
		}

	}
}
