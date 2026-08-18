import java.util.Scanner;

public class SydneyDurrance5_1 {

    public static void main(String[] args) { // guess #s 1
        
        Scanner input = new Scanner(System.in);
        
        int userGuess; 
        int randomNumber;
        int guessCount = 0;
        
        while (true) {
            // Generate new random number each round
            randomNumber = (int)(Math.random() * 11);

            System.out.print("Enter a number between 0 and 10: ");
            userGuess = input.nextInt();
            guessCount++;

            if (userGuess < 0 || userGuess > 10) {
                System.out.println("Invalid number! Please enter a number between 0 and 10.");
            } 
            
            if (userGuess == randomNumber) {
                break; // exit loop if match
            } else {
                System.out.println("Incorrect! Random number was: " + randomNumber);
            }
        }

        System.out.println("Congrats! You matched the number: " + randomNumber);
        System.out.println("Total guesses: " + guessCount);

        
        
    }
    
}
