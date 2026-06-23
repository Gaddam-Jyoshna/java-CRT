import java.util.Scanner;
public class lcmhcf {
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
       /* int a=sc.nextInt();
        int b=sc.nextInt();
        int max=Math.max(a,b);
       //if(a>b){max=a}
       int temp=max;
        if(max%a==0 && max%b==0)
        {
            System.out.print("LCM Found"+" "+max);
           
        }
        else{
            while(true)
            {
                if(max%a== 0&& max%b==0)
                {
                    System.out.print("Lcm was"+max);
                    break;
                }
                else{
                    max=max+temp;
                }
            }
        }
            */


   /* int num1=sc.nextInt();
    int num2=sc.nextInt();
    int min=Math.min(num1,num2);
    for(int i=min;i>=1;i--)
    {
        if(num1%i==0 && num2%i==0)
        {
            System.out.print("HCF Found"+" "+i);
            break;
        }
    }*/

    //Specual factorial  number like 145=>1!+4!+5!==145
    int n=sc.nextInt();
    int temp=n;
    int sum=0;
    while(n>0){
        int fact=1;
       int digit=n%10;
        for(int i=1;i<=digit;i++){
            fact=fact*i;
            
            
        }
        System.out.print(fact+ " ");
        sum=sum+fact;
        n=n/10;
    }
    if(temp==sum){
    System.out.print("Yes,it is a special number ");
    } 
    else{
        System.out.print("No,it is not a special number");
    }
    
}
}
