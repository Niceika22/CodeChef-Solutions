// Problem: CHOPRT - Chef And Operators
// Link: https://www.codechef.com/practice/course/logical-problems/DIFF800/problems/CHOPRT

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
		    if(a>b){
		        System.out.println(">");
		    }else if(a<b){
		        System.out.println("<");
		    }else{
		        System.out.println("=");
		    }
		}

	}
}
