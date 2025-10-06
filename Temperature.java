import java.util.Scanner; // import the thingy to be able to read from the keyboard :-)

 /**
 * 1) Prompts the user to enter a number(C or F)
 * 2) Converts temperature between Fahrenheit and Celsius
 * 3) Asks if they want to convert another temperature (do-while)
 *
 * @author Charita Sree Potluri, charitasreepotluri@gmail.com
 * @version v1.0
 * @since 10-5-2025
 */
public class Temperature {

    public static void main(String[] args) {
        double inputTemp, outputTemp;
        char inputUnit;             
        String userChoice;          
        Scanner sc = new Scanner(System.in); 

        do {
            System.out.print("Enter a whole number, a space, and C or F (ie 100 F converts to Cels): ");
            inputTemp = sc.nextDouble();
            inputUnit = sc.next().trim().toUpperCase().charAt(0); 

            while (inputUnit != 'C' && inputUnit != 'F') {
                System.out.print("Enter C to convert to F or F to convert to C: ");
                inputUnit = sc.next().trim().toUpperCase().charAt(0);
            }

            if (inputUnit == 'F') {
                outputTemp = (inputTemp - 32) * (5.0 / 9);
                System.out.printf("%.0fF converted is: %.1fC\n", inputTemp, outputTemp);
            } else {
                outputTemp = (inputTemp * (9.0 / 5)) + 32;
                System.out.printf("%.0fC converted is: %.1fF\n", inputTemp, outputTemp);
            }

            System.out.print("Do you want to calculate another temp? If so, enter yes otherwise no: ");
            userChoice = sc.next();

        } while (userChoice.equalsIgnoreCase("yes"));

        sc.close(); 
    } 
} 
