// Problem: CREDCOINS - CRED Coins
// Link: https://www.codechef.com/practice/course/logical-problems/DIFF800/problems/CREDCOINS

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
		    int x=input.nextInt();
		    int y=input.nextInt();
		    int d=x*y;
		    int val=d/100;
		    System.out.println(val);
		}

	}
}
