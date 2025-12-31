package Workshop_Q2;


/**
 * Write a description of class CalculationSecond here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.Scanner;
public class CalculationSecond extends Calculation
{
    int num;
    long fact=1;
    void factorial()
    {
        System.out.println("Enter the number of which you wanna get Factorial of: ");
        Scanner sc= new Scanner(System.in);
        num=sc.nextInt();
        for(int i=1; i<=num;i++)
        {
            fact=fact*i;
        }
        System.out.println("\nThe factorial is: " +fact);
    }
}