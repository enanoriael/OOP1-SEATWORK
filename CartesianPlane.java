import java.util.Scanner;

public class CartesianPlane {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter X coordinate: ");
        double x = input.nextDouble();
        System.out.print("Enter Y coordinate: ");
        double y = input.nextDouble();
        
        if (x == 0 && y == 0) {
            System.out.println("The point is at the Origin.");
        } else if (x == 0) {
            System.out.println("The point lies on the Y-Axis.");
        } else if (y == 0) {
            System.out.println("The point lies on the X-Axis.");
        } else if (x > 0 && y > 0) {
            System.out.println("The point is in Quadrant I.");
        } else if (x < 0 && y > 0) {
            System.out.println("The point is in Quadrant II.");
        } else if (x < 0 && y < 0) {
            System.out.println("The point is in Quadrant III.");
        } else {
            System.out.println("The point is in Quadrant IV.");
        }
        input.close();
    }
}
