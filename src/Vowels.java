import java.lang.reflect.Array;

public class Vowels {
public static void main(String[] args) {
	String input = "Narendra reddy is the King the Pirate on Day";
	String lowerInput = input.toLowerCase();
	char [] arr = lowerInput.toCharArray();
	
	int count = 0;
	for(int i = 0; i < arr.length; i++) {
		if(arr[i] == 'a' || arr[i] == 'e' || arr[i] == 'i' || arr[i] == 'o' || arr[i] =='u') {
			count++;
		}
	}
	
	System.out.println("Original String: " + input);
	System.out.println("Number of Vowels: " + count);
}
}
