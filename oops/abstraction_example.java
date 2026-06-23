abstract class vehicle{
 abstract void run();
 public void brake(){
    System.out.println("Brake is working");
 }

}
class Car extends vehicle{
    public void run(){
        System.out.println("Car is runnning");
    }

}
class abstraction_example{
    public static void main(String[] args)
    {
        Car c=new Car();
        c.run();
        c.brake();
    }
}
   /*
interface Accerlator{
    void accerlator();
}
interface Run{
    void run(); 
}
class Car implements Accerlator,Run{
    public void accerlator(){
        System.out.println("Car is Racing");
    }
    public void run(){
        System.out.println("Car is running");
    }
}
public class abstraction_example {
    public static void main(String[] args){
        Car c=new Car();
        c.run();
        c.accerlator();
    }
    
}
*/