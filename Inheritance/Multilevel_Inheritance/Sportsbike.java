package Multilevel_Inheritance;


/**
 * Write a description of class Sportsbike here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Sportsbike extends Bike
{
   void speed()
   {
       System.out.println("Sports Bike are fast");
   }
   
   public static void main(String[]args)
   {
       Sportsbike sb= new Sportsbike();
       sb.start();
       sb.twoWheeler();
       sb.speed();
   }
}