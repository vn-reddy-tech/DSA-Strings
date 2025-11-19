
public class ReversingAStringWithoutTempValue {

	public static void main(String[] args) {
		
		String input = "Narendra";
		
		char[] charArray = input.toCharArray();
		
		int left = 0;
		int right = charArray.length - 1;
		
		while(left < right) {
			charArray[left] = (char) (charArray[left] ^ charArray[right]);
			charArray[right] = (char) (charArray[left] ^ charArray[right]);
			charArray[left] = (char) (charArray[left] ^ charArray[right]);
			
			left++;
			right--;
		}
		
		String ReversedString = new String(charArray);
		System.out.println(ReversedString);
	}
	
}
