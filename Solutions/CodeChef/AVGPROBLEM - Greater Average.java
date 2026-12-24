// Problem: AVGPROBLEM - Greater Average
// Link: https://www.codechef.com/practice/course/logical-problems/DIFF800/problems/AVGPROBLEM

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
		    int d=a+b;
		    double avg=d/2.0;
		    if(c<avg){
		        System.out.println("YES");
		    }else{
		        System.out.println("NO");
		    }
		}

	}
}
