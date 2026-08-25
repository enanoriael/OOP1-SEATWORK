import java.util.Scanner;

public class TaxCalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter gross salary: ");
        double salary = input.nextDouble();
        double tax = 0;
        
        if (salary <= 50000) {
            tax = salary * 0.10;
        } else if (salary <= 100000) {
            tax = 5000 + ((salary - 50000) * 0.15);
        } else if (salary <= 200000) {
            tax = 15000 + ((salary - 100000) * 0.20);
        } else {
            tax = 35000 + ((salary - 200000) * 0.25);
        }
        
        System.out.printf("Tax Due: P %.2f\n", tax);
        input.close();
    }
}
