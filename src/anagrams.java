import java.util.*;
public class anagrams {
  public static void main(String[] args) {
	
	  String str1 = "Listen";
	  String str2 = "Silent";
	  
	  str1 = str1.toLowerCase();
	  str2 = str2.toLowerCase();
	  
	  boolean result= false;
	  if(str1.length() == str2.length()) {
		  char[] arr1 = str1.toCharArray();
		  char[] arr2 = str2.toCharArray();
		  
		  Arrays.sort(arr1);
		  Arrays.sort(arr2);
		  result =Arrays.equals(arr1, arr2);
		  System.out.println("Are the String anagrams? " + result);
	  }
	  else {
		  System.out.println("Are the String anagrams? " + result);
	  }
}
}
