class Student{
    String sname;
    int srollno;
    int sdepartment;
    Student(String name,int rollno,int department){
        sname=name;
        srollno=rollno;
        sdepartment=department;
        

        

    }
    void printing(){
        System.out.println(sname);
        System.out.println(srollno);
        System.out.println(sdepartment);
    }

}

public class Student_Details  {
    public static void main(String[] args){
        Student s1=new Student("jyoshna",21,64);
        s1.printing();

    }
    
}
