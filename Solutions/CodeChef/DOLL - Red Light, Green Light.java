// Problem: DOLL - Red Light, Green Light
// Link: https://www.codechef.com/practice/course/arrays/ARRAYS/problems/DOLL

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
		    int k=input.nextInt();
		    int count=0;
		    int arr[]=new int[n];
		    for(int i=0;i<n;i++){
		        arr[i]=input.nextInt();
		        if(arr[i]>k){
		            count++;
		        }
		        
		    }
		    System.out.println(count);
		}

	}
}
