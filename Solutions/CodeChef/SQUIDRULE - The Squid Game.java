// Problem: SQUIDRULE - The Squid Game
// Link: https://www.codechef.com/practice/course/arrays/ARRAYS/problems/SQUIDRULE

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
		    int arr[]=new int[n];
		    int min=Integer.MAX_VALUE;
		    int sum=0;
		    for(int i=0;i<n;i++){
		        arr[i]=input.nextInt();
		        sum=sum+arr[i];
		        if(arr[i]<min){
		            min=arr[i];
		        }
		    }
		    System.out.println(sum-min);
		}

	}
}
