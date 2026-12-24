// Problem: WCC - World Chess Championship
// Link: https://www.codechef.com/practice/course/strings/STRINGS/problems/WCC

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
		    String s=input.next();
		    
		    int carlsen=0;
		    int chef=0;
		    
		    for(int i=0;i<s.length();i++){
		        char ch=s.charAt(i);
		        
		        if(ch=='C'){
		            carlsen++;
		        }else if(ch=='N'){
		            chef++;
		        }
		    }
		    
		    if(carlsen>chef){
		        System.out.println(60*x);
		    }else if(carlsen==chef){
		        System.out.println(55*x);
		    }else{
		        System.out.println(40*x);
		    }
		}

	}
}
