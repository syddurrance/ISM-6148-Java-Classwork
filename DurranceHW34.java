import java.util.Scanner;

public class DurranceHW34 {

    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] numbers = new int[10]; // Array store 10 integers

        // enter 10 integers, anything over 10 will not print 
        System.out.println("Enter 10 integer numbers:");
        for (int i = 0; i < 10; i++) {
            numbers[i] = input.nextInt();
        }

        // numbers in reverse order
        System.out.println("Numbers in reverse order:");
        for (int i = 9; i >= 0; i--) {
            System.out.print(numbers[i] + " ");
        }
    }
       
        
        
        
    }
    
