// Problem: CHEFGAMES - Chefland Games
// Link: https://www.codechef.com/practice/course/logical-problems/DIFF800/problems/CHEFGAMES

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
		    int arr[]=new int[4];
		    int sum=0;
		    for(int i=0;i<4;i++){
		        arr[i]=input.nextInt();
		        sum=sum+arr[i];
		        
		    }
		    
		        if(sum>0){
		            System.out.println("OUT");
		        }else{
		            System.out.println("IN");
		        }
		    
		    
		}

	}
}
