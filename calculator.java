import java.util.Scanner;
class calculator{
    public static int add(int a,int b){
        int c=a+b;
        return c;
    }
    public  static int sub(int n,int m){
        int l=n-m;
        return l;
    }
     public static int mul(int p,int q){
        int r=p*q;
        return r;
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int a =sc.nextInt();
        int b=sc.nextInt();
        int choice=sc.nextInt();
        switch(choice){
            case 1:System.out.println("Addition of two numbers"+add(a,b));
            break;
            case 2:System.out.println("subtraction of two numbers"+sub(a,b));
            break;
            case 3:System.out.println("multiplication of two numbers"+mul(a,b));
            break;
            default:System.out.print("Enter valid choice");
        }
    }

}