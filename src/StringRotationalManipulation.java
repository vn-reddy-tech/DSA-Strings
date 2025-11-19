
public class StringRotationalManipulation {
public static void main(String[] args) {
	String input = "JavaProgrammming";
	int position = 5;
	String direction = "left";
	
	int len = input.length();
	position = position % len;
	
	String rotated = "";
	
	if(direction.equals("left")) {
		rotated = input.substring(position) + input.substring(0,position);
	}
	
	else if(direction.equals("right")) {
		rotated = input.substring(len- position) + input.substring(0,len - position);
	}
	
	else {
		System.out.println("Invalid direction! Please enter 'left' or 'right' ");
		return;
	}
	System.out.println("Rotated String: " + rotated);
	
}
}
