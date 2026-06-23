import java.util.Scanner;

public class VehicleFine {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println(" Eneter size of the Array");
        int size=sc.nextInt();
        System.out.println("Enter the date");
        int date=sc.nextInt();
        System.out.println("Enter fine amount");
        int fine=sc.nextInt();
        int evencount=0;
        int oddcount=0;
        int[] arr =new int[size];
        System.out.println("Enter array elements");
        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();
        }
        for(int i=0;i<arr.length;i++){
            if(arr[i]%2==0)
            {
                evencount++;
            }
            else{
                oddcount++;
            }
        }
        if(date%2==0){
            System.out.println("Total fine:"+oddcount*fine);
        }
        else{
            System.out.println("Total fine:"+evencount*fine);
        }

    }

    
}
