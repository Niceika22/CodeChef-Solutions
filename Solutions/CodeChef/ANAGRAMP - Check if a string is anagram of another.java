// Problem: ANAGRAMP - Check if a string is anagram of another
// Link: https://www.codechef.com/practice/course/strings-intermediate/STRINGSP02/problems/ANAGRAMP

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
		String a=input.nextLine();
		String b=input.nextLine();
		char a1[]=a.toCharArray();
		char b1[]=b.toCharArray();
		Arrays.sort(a1);
		Arrays.sort(b1);
		if(Arrays.equals(a1,b1)){
		    System.out.println("YES");
		}else{
		    System.out.println("NO");
		}
		}
	}
}
