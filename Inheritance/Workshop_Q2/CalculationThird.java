package Workshop_Q2;


/**
 * Write a description of class CalculationThird here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.Scanner;
public class CalculationThird extends CalculationSecond
{
    int Dividend;
    int Divisor;
    
    void division()
    {
      Scanner sc= new Scanner(System.in);
      System.out.println("Enter the Dividend: ");
      Dividend = sc.nextInt();
      System.out.println("Enter the Divisor: ");
      Divisor=sc.nextInt();
      
      int Div = Dividend/Divisor;
      
      System.out.println("\nDivision: " +Div);
    }
}