package mytest;

import java.io.InputStream;
import java.util.HashMap;
import java.util.Scanner;

public class JavaPrograms {

	public static void main(String[] args) {
	
String name = "nelson britto";

  char[] l = name.toCharArray();
  
  HashMap<Character, Integer> my = new HashMap<Character, Integer>();
  
  for (Character sp : l) {
	  if(my.containsKey(sp))
	  {
		  int x = my.get(sp);
		  my.put(sp, x+1);
	  }
	  else
		  my.put(sp, 1);
	
}
  System.out.println(my);

	}
	
}