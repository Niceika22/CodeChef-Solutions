// Problem: HELIUM3 - Chef and NextGen
// Link: https://www.codechef.com/practice/course/logical-problems/DIFF800/problems/HELIUM3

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
		    int x=input.nextInt();
		    int y=input.nextInt();
		    if(a*b<=x*y){
		        System.out.println("Yes");
		    }else{
		        System.out.println("No");
		    }
		}

	}
}
