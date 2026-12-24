// Problem: PASSWD - Password
// Link: https://www.codechef.com/practice/course/strings-intermediate/STRINGSP02/problems/PASSWD

import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		Scanner input=new Scanner(System.in);
		int t=input.nextInt();
		input.nextLine();
		while(t-->0){
		String s=input.nextLine();
		if(s.length()>=10 && s.matches("(?=.*[a-z])(?=.*.[A-Z].+)(?=.*.[0-9].+)(?=.*.[@#%?&].+).{10,}")){
		    System.out.println("YES");
		}else{
		    System.out.println("NO");
		}
		}
	}
}
