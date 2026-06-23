// import java.util.Scanner;


// public class Examquestions {

//     public static boolean isprime(int n){
//         if(n < 2)
//             return false;

//         for(int i = 2; i * i <= n; i++){
//             if(n % i == 0){
//                 return false;
//             }
//         }
//         return true;
//     }

//     public static void main(String[] args) {

//         Scanner sc = new Scanner(System.in);

//         int f = sc.nextInt();
//         int l = sc.nextInt();

//         int count = 0;

//         for(int i = f; i <= l; i++){
//             if(isprime(i)==true){
//                 System.out.println(i);   // printing prime
//                 count++;
//             }
//         }

//         System.out.println("Total primes: " + count);
//     }
// }
    
 //SET 1 QUESTION   
//     //     int value=sc.nextInt();
//     //     int r=sc.nextInt();
//     //     int sum=0;
//     //     while(value>0){
//     //           int rem=value%10;
//     //           sum=sum+rem;
//     //           value=value/10;
//     //     }
//     //     sum=sum*r;
//     //     System.out.println("Addition of digits with r is "+sum);
//     //     int add=0;
//     //     while(sum>0){
//     //         int rem2=sum%10;
//     //         add=add+rem2;
//     //         sum=sum/10;
//     //     }
//     //   System.out.print("Addition of single digit: "+add);

//    //PRIMES NUMBERS CHECKING AND COUNTING IN A GIVEN RANGE
import java.util.Scanner;
class Examquestions{
    public static boolean isprime(int n)
    {
         if(n < 2)
            return false;
        if(n==2||n==3||n==5)
        {
            return true;
        }

        for(int i = 2; i <n; i++)
        {
            if(n % i == 0)
            {
                return false;
            }
        }
         return true;
    
    
   
    }
public static void main(String[] args)

{
     Scanner sc = new Scanner(System.in);
     System.out.println("Enter the number");
    int num = sc.nextInt();
    
    int count=0;
    for(int i=2;i<=num;i++){
        if(isprime(i)==true)
        {
            //System.out.println("Prime numbers are"+i);
            int sum=0;
            int temp=i;
            while(temp>0){
                int rem=temp%10;
                sum=sum+rem;
                temp=temp/10;
            }
            if(isprime(sum)==true){
            System.out.println("Prime numbers are"+i);
            }
            else{
                continue;
            }

        }
    }
    
}
}
        