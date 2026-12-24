// Problem: NOTEBOOK - Count the Notebooks
// Link: https://www.codechef.com/practice/course/logical-problems/DIFF800/problems/NOTEBOOK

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
		    int total=n*100;
		    System.out.println(total/10);
		}
	}
}
