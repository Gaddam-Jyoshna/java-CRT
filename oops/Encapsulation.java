class Student{
    public int rollno;
    public String name;
    private int marks;
    public void display(){
        System.out.println(rollno);
        System.out.println(name);
     
    }
    public void setmarks(int m)
    {
        marks=m;
    }
    public  int getmarks(){
        return marks;
    }
}
public class Encapsulation {
    public static void main(String[] args){

        Student s1=new Student();
        s1.rollno=21;
        s1.name="Jyoshna";
        s1.display();
        s1.setmarks(99);
        System.out.print(s1.getmarks());

    }
    
}
