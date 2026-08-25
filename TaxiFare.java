import java.util.Scanner;

public class TaxiFare {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter distance in meters: ");
        double distance = input.nextDouble();
        
        double fare = 20.00;
        if (distance > 300) {
            double excessDistance = distance - 300;
            double zones = Math.ceil(excessDistance / 200.0);
            fare += zones * 2.00;
        }
        
        System.out.printf("Total Fare: P %.2f\n", fare);
        input.close();
    }
}
