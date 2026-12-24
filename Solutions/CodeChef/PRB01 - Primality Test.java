// Problem: PRB01 - Primality Test
// Link: https://www.codechef.com/practice/course/logical-problems/DIFF800/problems/PRB01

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
		    int count=0;
		    
		    if(n<=1){
		        System.out.println("no");
		        
		    }else{
		        for(int i=1;i<=n;i++){
		            if(n%i==0){
		                count++;
		            }
		        }
		     if(count==2){
		        System.out.println("yes");
		    }else{
		        System.out.println("no");
		    }
		    }
		    
		}

	}
}
