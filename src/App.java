import java.util.InputMismatchException;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        
        // sc.close();

        while (true) {
            try {
                System.out.print("Enter a value: ");
                int a = sc.nextInt();
                System.out.print("Enter b value: ");
                int b = sc.nextInt();
                double result = a / b;
                System.out.println(result);
                break;
            } catch (ArithmeticException ex) {
                System.out.println(ex.getMessage());

            } catch (InputMismatchException ex) {
                System.out.println("Error: Please enter only integer numbers.");
                sc.nextLine();//buffer clear
            } finally {
                System.out.println("Now code is working!");
            }
        }
        sc.close();
    }
}
