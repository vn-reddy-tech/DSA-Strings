public class FrequencyCount {
    public static void main(String[] args) {
       
        String input = "ExampleStringS"; 
        String counted = "";

        System.out.println("Character Frequencies:");

        for (int i = 0; i < input.length(); i++) {
            char currentChar = input.charAt(i);

            if (counted.indexOf(currentChar) != -1) {
                continue;
            }

            int count = 0;
            for (int j = 0; j < input.length(); j++) {
                if (input.charAt(j) == currentChar) {
                    count++;
                }
            }

            System.out.println(currentChar + ": " + count);
            counted += currentChar;
        }
    }
}
