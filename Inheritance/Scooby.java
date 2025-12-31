
/**
 * Write a description of class Scooby here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Scooby extends Dogs
{
    void cartoon(){
      System.out.println(" Scooby is a cartoon");   
    }
    void name(){
        System.out.println("Scooby-do-bi-do");
    }
    void color(){
        System.out.println("Brown");
    }
    public static void main(String[]args){
        Scooby s1= new Scooby();
        s1.cartoon();
        s1.name();
        s1.color();
        
        s1.bark();
    }
}