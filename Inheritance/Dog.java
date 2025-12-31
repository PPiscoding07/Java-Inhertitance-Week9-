
/**
 * Write a description of class Dog here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Dog extends Animal
{
    void bark()
    {
        System.out.println("Dog barks");
    }
    
    public static void main(String[]args){
        Dog d1=new Dog();
        d1.eat(); //inherited method
        d1.bark(); //class method
    }
}