package Workshop_Q2;


/**
 * Write a description of class InheritanceApply here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class InheritanceApply
{
   public static void main(String[]args)
   {
       Calculation c=new Calculation();
       CalculationSecond cs= new CalculationSecond();
       CalculationThird ct= new CalculationThird();
       
       //Calculation Class
       c.add();
       c.subtract();
       c.multiply();
       
       //CalculationSecond Class
       cs.factorial();
       
       //CalculationThird Class
       ct.division();
   }
}