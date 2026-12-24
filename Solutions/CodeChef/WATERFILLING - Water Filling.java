// Problem: WATERFILLING - Water Filling
// Link: https://www.codechef.com/practice/course/logical-problems/DIFF800/problems/WATERFILLING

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
		    int arr[]=new int[3];
		    int sum=0;
		    for(int i=0;i<3;i++){
		        arr[i]=input.nextInt();
		        sum=sum+arr[i];
		    }
		    
		        if(sum<2){
		            System.out.println("Water filling time");
		        }else{
		            System.out.println("Not now");
		        }
		    
		}

	}
}
