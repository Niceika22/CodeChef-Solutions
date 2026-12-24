// Problem: TITLECASE - Convert String to Title Case
// Link: https://www.codechef.com/practice/course/strings/STRINGS/problems/TITLECASE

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
		    String s1[]=s.split(" ");
		    for(int i=0;i<s1.length;i++){
		        String word=s1[i];
		        if(!word.equals(word.toUpperCase())){
		            s1[i]=word.substring(0,1).toUpperCase()+word.substring(1).toLowerCase();
		        }
		    }
		    System.out.println(String.join(" ",s1));
		}

	}
}
