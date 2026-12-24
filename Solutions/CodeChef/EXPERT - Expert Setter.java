// Problem: EXPERT - Expert Setter
// Link: https://www.codechef.com/practice/course/logical-problems/DIFF800/problems/EXPERT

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
		    double c=x/2.0;
		    if(Math.ceil(c)<=y){
		        System.out.println("YES");
		    }else{
		        System.out.println("NO");
		    }
		}

	}
}
