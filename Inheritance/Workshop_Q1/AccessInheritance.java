package Workshop_Q1;


/**
 * Write a description of class AccessInheritance here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class AccessInheritance extends Department 

{
   public static void main(String[]args)
   {
       AccessInheritance a= new AccessInheritance();
       ServiceDep sd=new ServiceDep();
       FinanceDep fd=new FinanceDep();
       a.depinfo();
       fd.Finances();
       sd.Services();
   }
}