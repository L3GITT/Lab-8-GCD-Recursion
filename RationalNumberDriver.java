import java.util.Scanner;

public class GCDDriver {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
      
        System.out.print("Enter positive integer as numerator: ");
        int numerator = scanner.nextInt();
  
        System.out.print("Enter positive integer as denominator: ");
        int denominator = scanner.nextInt();
        RationalNumber rational = new RationalNumber(numerator, denominator);
        int gcd = rational.gcd();
        System.out.println("Greatest common denominator of " + 
                         rational.toString() + " is " + gcd);
        
        scanner.close();
    }
}
