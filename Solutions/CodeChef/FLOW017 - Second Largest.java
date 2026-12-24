// Problem: FLOW017 - Second Largest
// Link: https://www.codechef.com/practice/course/logical-problems/DIFF800/problems/FLOW017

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
		    int a=input.nextInt();
		    int b=input.nextInt();
		    int c=input.nextInt();
		    int arr[]={a,b,c};
		    Arrays.sort(arr);
		    System.out.println(arr[1]);
		}

	}
}
