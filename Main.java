class Basics{
    int name;
    int depart;
   static String college="VAAGDEVI";
}
public class Main {
    public static void main(String[] args) {
        Basics b1=new Basics();
        b1.name=10;
        b1.depart=20;
        Basics b2=new Basics();
        b2.name=20;
        b2.depart=23;
        System.out.println(b2.name);
        System.out.println(b2.depart);
         System.out.println(Basics.college);

        System.out.println();
        System.out.println(b1.name);
        System.out.println(b1.depart);
        System.out.println(Basics.college);

    }
    
}
