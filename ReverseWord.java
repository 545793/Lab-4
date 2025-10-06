import java.util.Scanner; // Yup you guessed it we need to import something to get user keyboard input

/**
* 1) Prompts the user to enter a line of words.
* 2) For each word, the program moves the first letter to the end and then reverses it
* 3) and then checks if the flipped word matches the original
*
* @author Charita Sree Potluri, charitasreepotluri@gmail.com
* @version v1.0
* @since 10-5-2025
*/

public class ReverseWord {

    public static void main(String[] args) {
        String word, remaining, combined, flipped;
        char firstLetter;
        Scanner sc = new Scanner(System.in); 
        String repeat;

        do {
            System.out.print("Enter words separated by a space ending with the word quit: ");
            String line = sc.nextLine();
            Scanner lineScanner = new Scanner(line); 

            word = lineScanner.next().toLowerCase(); 
            while (!word.equals("quit")) {
                combined = "";
                flipped = "";

                firstLetter = word.charAt(0);

                remaining = word.substring(1);
                
                combined = remaining + firstLetter;

                for (int i = combined.length() - 1; i >= 0; i--) {
                    flipped += combined.charAt(i);
                }

                if (flipped.equals(word)) {
                    System.out.println(word + " works");
                } else {
                    System.out.println(word + " does not work");
                }

                if (lineScanner.hasNext()) {
                    word = lineScanner.next().toLowerCase();
                } else {
                    break;
                }
            }

            System.out.print("Enter yes to process another line? ");
            repeat = sc.nextLine();

        } while (repeat.equalsIgnoreCase("yes"));

        sc.close(); 
    } 
} 
