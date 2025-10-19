import java.util.Scanner;

public class ConcaveMirror {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== CONCAVE MIRROR FOCAL LENGTH VERIFICATION ===");
        
        // i) Accept object distance u and image distance v from user
        System.out.print("Enter object distance u (cm): ");
        double u = scanner.nextDouble();
        
        // Make u negative for concave mirror
        u = -Math.abs(u);
        
        System.out.print("Enter image distance v (cm): ");
        double v = scanner.nextDouble();
        
        // ii) Calculate focal length using mirror formula
        double focalLength = 1 / ((1/v) + (1/u));
        
        // iii) Display focal length and check acceptability
        System.out.printf("Calculated focal length: %.2f cm%n", focalLength);
        
        // Check if focal length is within acceptable range (21.0cm to 25.0cm)
        if (focalLength >= 21.0 && focalLength <= 25.0) {
            System.out.println("Result: ACCEPTABLE - Focal length is within range (21.0cm - 25.0cm)");
        } else {
            System.out.println("Result: NOT ACCEPTABLE - Focal length is outside range (21.0cm - 25.0cm)");
        }
        
        scanner.close();
    }
}