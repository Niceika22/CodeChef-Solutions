// Problem: SUBSCRIBE_ - Subscriptions
// Link: https://www.codechef.com/practice/course/logical-problems/DIFF800/problems/SUBSCRIBE_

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
		    double d=n/6.0;
		    int ans=(int)Math.ceil(d)*x;
		    System.out.println(ans);
		    
		}

	}
}
