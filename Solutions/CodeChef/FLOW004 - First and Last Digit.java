// Problem: FLOW004 - First and Last Digit
// Link: https://www.codechef.com/practice/course/basic-programming-concepts/DIFF500/problems/FLOW004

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
		    int lastdigit=n%10;
		    int firstdigit=n;
		    while(firstdigit>=10){
		        firstdigit=firstdigit/10;
		    }
		    System.out.println(firstdigit+lastdigit);
		}

	}
}
