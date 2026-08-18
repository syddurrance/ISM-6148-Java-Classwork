import java.util.Scanner;

public class SydneyDurrance8 {

    
     public static double[][] create2DArray() {
        Scanner input = new Scanner(System.in);

        // How many rows?
        System.out.print("Enter number of rows: ");
        int rows = input.nextInt();

         // How many columns?
        System.out.print("Enter number of columns: ");
        int cols = input.nextInt();

        // Creating 2D array
        double[][] array = new double[rows][cols];

        // Array w/ inputs
        System.out.println("Enter array value:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print("Enter value for array [" + i + "][" + j + "]: ");
                array[i][j] = input.nextDouble();
            }
        }

        return array;
    }

    // Method to test
    public static void main(String[] args) {
        
        // method to build the array
        double[][] myArray = create2DArray();

        // Array displayed 
        System.out.println("\nThe values of the array are as follows:");
        for (int i = 0; i < myArray.length; i++) {
            for (int j = 0; j < myArray[i].length; j++) {
                System.out.print(myArray[i][j] + "\t");
            }
            System.out.println(); // new line
        }
    }
    
}
