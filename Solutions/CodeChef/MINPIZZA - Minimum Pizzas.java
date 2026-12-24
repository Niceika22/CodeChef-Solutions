// Problem: MINPIZZA - Minimum Pizzas
// Link: https://www.codechef.com/practice/course/logical-problems/DIFF800/problems/MINPIZZA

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
		    int c=n*x;
		    int ans=(c+3)/4;
		    System.out.println(ans);
		}

	}
}
