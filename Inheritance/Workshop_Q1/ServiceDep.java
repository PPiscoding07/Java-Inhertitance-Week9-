package Workshop_Q1;


/**
 * Write a description of class ServiceDep here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.Scanner;
public class ServiceDep extends Department
{
   int Staffs_noS;  
   public void Services()
    {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter total num of staffs in Service Department");
        int Staffs_noS= sc.nextInt(); 
        
        System.out.println("\nNo. of staffs in Service department is: " +Staffs_noS);
    }
}