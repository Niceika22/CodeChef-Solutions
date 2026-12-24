// Problem: CHEFCAND - Chef and Candies
// Link: https://www.codechef.com/practice/course/logical-problems/DIFF800/problems/CHEFCAND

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
		    int x=input.nextInt();
		    int c=0;
		    if(n<=x){
		        System.out.println(c);
		    }else{
		        int d=n-x;
		        int e=(d+3)/4;
		        System.out.println(e);
		    }
		}

	}
}
