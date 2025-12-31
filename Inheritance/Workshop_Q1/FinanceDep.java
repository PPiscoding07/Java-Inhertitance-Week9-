package Workshop_Q1;


/**
 * Write a description of class FinanceDep here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.Scanner;
public class FinanceDep extends Department
{
    int Staffs_noF;
    public void Finances()
    {
        Scanner sc= new Scanner(System.in);
        System.out.println("\nEnter total num of staffs in Finance Department");
        int Staffs_noF= sc.nextInt(); 
        
        System.out.println("\nNo. of staffs in Finance department is: " +Staffs_noF);
    }
}