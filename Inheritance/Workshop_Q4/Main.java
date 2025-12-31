package Workshop_Q4;


/**
 * Write a description of class Main here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */

public class Main
{
    public static void main(String[]args)
    {
        //Bike Object
        Bike b= new Bike();
        
        b.regNum="BA-09-PA-8890";
        b.brand="Harley David-putra";
        b.price=350000;
        b.numofDoors=0;
        b.engineCC=2000;
        
        //truck object
        
        Truck t=new Truck();
        
        t.regNum="LU-87-TA-7765";
        t.brand="TATA";
        t.price=10400000;
        t.numofDoors=4;
        t.loadCapacity="1000 Tons";
        
        
        System.out.println("Bike Brand: " + b.brand);
        System.out.println("Bike Engine CC: " + b.engineCC);

        System.out.println("Truck Brand: " + t.brand);
        System.out.println("Truck Load Capacity: " + t.loadCapacity + " kg");
    }
}