package javaprogramtest;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

public class Sumofaddnumber {
	
	public static void main(String[] args) {
	
int a= 1298;
System.out.println(call( a));

	
		}
	
	private static  int call(int a) {
		int sum = 0;
		if(a==0) {
			return sum;
		}
		else {
			sum +=(a%10);
			call(a/10);
		}
		return sum;
	
		
	}
			
	
	}

