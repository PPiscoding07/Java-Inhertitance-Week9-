package Workshop_Q1;


/**
 * Write a description of class Department here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.Scanner;
public class Department
{
    String dep_head;
    public void depinfo()
    {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter Department Name: ");
        dep_head= sc.nextLine(); 
        
        System.out.println("Department Head: " +dep_head);
    }
}