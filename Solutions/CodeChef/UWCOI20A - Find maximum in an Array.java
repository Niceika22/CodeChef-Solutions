// Problem: UWCOI20A - Find maximum in an Array
// Link: https://www.codechef.com/practice/course/arrays/ARRAYS/problems/UWCOI20A

import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		Scanner input=new Scanner(System.in);
		int T=input.nextInt();
		
		while(T-->0){
		    int n=input.nextInt();
	    	int arr[]=new int[n];
	    	int max=Integer.MIN_VALUE;
		    for(int i=0;i<n;i++){
		        arr[i]=input.nextInt();
		        if(arr[i]>max){
		            max=arr[i];
		        }
		        
		    }
		    System.out.println(max);
		}

	}
}
