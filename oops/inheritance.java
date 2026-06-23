class Animal{
    String color="Black";
    void Bread(){
        System.out.println("Animals eat meat........");
    }
}
class Dog extends Animal{
    String color="Brown";
    void Legs(){
        System.out.println("Dogs have 4 legs.........");
        System.out.println(super.color);
    }
}
public class inheritance {
    public static void main(String[] args)
    {
        Dog d=new Dog();
        d.Legs();
       
        System.out.println(d.color);
        d.Bread();
    }
    
}
