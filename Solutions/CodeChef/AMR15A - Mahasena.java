// Problem: AMR15A - Mahasena
// Link: https://www.codechef.com/practice/course/logical-problems/DIFF800/problems/AMR15A

import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		Scanner input=new Scanner(System.in);
		int n=input.nextInt();
		int arr[]=new int[n];
		int even=0;
		int odd=0;
		for(int i=0;i<n;i++){
		    arr[i]=input.nextInt();
		    if(arr[i]%2==0){
		        even++;
		    }else{
		        odd++;
		    }
		}
		if(even>odd){
		    System.out.println("READY FOR BATTLE");
		}else{
		    System.out.println("NOT READY");
		}

	}
}
