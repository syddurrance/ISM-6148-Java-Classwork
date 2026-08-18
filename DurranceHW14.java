import java.util.Scanner;

public class DurranceHW14 {

    public static void main(String[] args) {
    
        Scanner input = new Scanner(System.in);
        
        double weight;
        System.out.println("Enter value for weight:");
        weight = input.nextDouble();
        
        double cost;
        
        if (weight < 0) {
            System.out.println("Invalid input." );
        }else if (0 < weight && weight <= 5) {
            cost = 15;
            System.out.println("cost = " + cost);
        }else if (5 < weight && weight <= 20) {
            cost = 8 + 3 * weight;
            System.out.println("cost = " + cost);
        }else if(20 < weight) {
            cost = 15 + 3 * weight;
            System.out.println("cost = " + cost);
        }
                    
        
       
        
    }
    
    
}
