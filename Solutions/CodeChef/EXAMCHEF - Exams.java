// Problem: EXAMCHEF - Exams
// Link: https://www.codechef.com/practice/course/logical-problems/DIFF800/problems/EXAMCHEF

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
		    int z=input.nextInt();
		    int val=x*y;
		    double d=val/2.0;
		    if(d<z){
		        System.out.println("YES");
		    }else{
		        System.out.println("NO");
		    }
		}

	}
}
