/**
 * utility class for getting user input from the console for code 
 * resuability
 * 
 * @author Jason He
 * @since 9/26/2025
 */

import java.util.Scanner;

public class Prompt 
{
    // static scanner = shared across all methods
    private static Scanner scanner = new Scanner(System.in);
    
    /**
     * gets a string input from the user
     * displays the prompt and returns whatever the user types 
     * @param prompt the message to display to the user
     * @return the complete line of text entered by the user
     */
    public static String getString(String prompt) 
    {
        System.out.print(prompt); 
        return scanner.nextLine(); // read entire line including spaces
    }
    
    /**
     * gets an integer input from the user
     * keeps prompting until user enters a valid number
     * @param prompt the message to display to the user
     * @return the integer entered by the user
     */
    public static int getInt(String prompt) 
    {
        System.out.print(prompt);
        
        // continues until valid number is entered
        while (!scanner.hasNextInt()) 
        {
            System.out.print("Please enter a valid integer: ");
            scanner.next(); // !! get rid of invalid input - was
            // having infinite loop issues earlier
        }
        
        int result = scanner.nextInt();
        scanner.nextLine(); // "eat" it
        return result;
    }
    
    /**
     * gets a double input from the user
     * keeps prompting until user enters a valid double
     * @param prompt the message to display to the user
     * @return the double value entered by the user
     */
    public static double getDouble(String prompt) 
    {
        System.out.print(prompt);
        
        // continues until valid double is entered
        while (!scanner.hasNextDouble()) 
        {
            System.out.print("Please enter a valid number: ");
            scanner.next(); // !! get rid of invalid input - was
            // having infinite loop issues earlier
        }
        
        double result = scanner.nextDouble(); 
        scanner.nextLine(); // "eat" it
        return result;
    }
}
