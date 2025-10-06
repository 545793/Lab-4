import java.util.Scanner; 

/**
* 1) Prompts the user for max width of stars
* 2) Makes sure that the width is odd 
* 3) Prints a diamond pattern using nested for-loops
*
* @author Charita Sree Potluri, charitasreepotluri@gmail.com
* @version v1.0
* @since 10-5-2025
*/
public class Stars2 {

    public static void main(String args[]) {
        int width, line, spaces, stars;
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter max width for stars: ");
        width = sc.nextInt();

        if (width % 2 == 0) {
            width++; 
        }

        int maxLines = width / 2 + 1; 

        for (line = 1, spaces = maxLines - 1; line <= maxLines; line++, spaces--) {
            for (int i = 1; i <= spaces; i++) {
                System.out.print(" ");
            }
            for (stars = 1; stars <= line * 2 - 1; stars++) {
                System.out.print("*");
            }
            System.out.println();
        }

        for (line = maxLines - 1, spaces = 1; line > 0; line--, spaces++) {
            for (int i = 1; i <= spaces; i++) {
                System.out.print(" ");
            }
            for (stars = 1; stars <= line * 2 - 1; stars++) {
                System.out.print("*");
            }
            System.out.println(); 
        }

        sc.close(); 
    } 
} 
