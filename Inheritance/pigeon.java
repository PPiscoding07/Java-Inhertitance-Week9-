
/**
 * Write a description of class pigeon here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class pigeon extends Bird
{
    void steerinnature()
    {
        System.out.println("Pigeon steers in nature");
    }
    
    public static void main(String[]args)
    {
        pigeon obj= new pigeon();
        obj.fly();
        obj.eat();
        obj.steerinnature();
    }
}