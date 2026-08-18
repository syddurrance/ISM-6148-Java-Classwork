class Car {
    int ListingPrice; // price listed for the car
    int Year;         // year car was built

    // Constructor to initialize the car
    Car(int listingPrice, int year) {
        ListingPrice = listingPrice;
        Year = year;
    }

    // Method for calculating the estimated price
    int getEstimatedPrice() {
        return 10000 + 100 * (Year - 2000);
    }
}

public class SydneyDurrance9_2 {
    
    
    public static void main(String[] args) {
        // Create a car object with arbitrary values
        Car myCar = new Car(11500, 2019);

        // Display estimated price
        int estimatedPrice = myCar.getEstimatedPrice();
        System.out.println("Listing Price: " + myCar.ListingPrice);
        System.out.println("Estimated Price: " + estimatedPrice);

        // Compare estimated price with listing price
        if (estimatedPrice > myCar.ListingPrice) {
            System.out.println("Estimated price is greater than listing price.");
        } else {
            System.out.println("Estimated price is NOT greater than listing price.");
        }
    }
}

