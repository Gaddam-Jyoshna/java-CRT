import java.util.*;
public class array {
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        // System.out.println("Enter the size of the array");
        // int size=sc.nextInt();
        // int[] arr=new int[size];
        // System.out.println("Enter the elements  array");
        // for(int i=0;i<size;i++)
        // {
        //     arr[i]=sc.nextInt();
            

        // }
        
        // int total=0;
        // for(int i=0;i<arr.length-1;i++)
        // {
        //     for(int j=i+1;j<arr.length;j++)
        //         {
        //         int sum=arr[i]+arr[j];
        //         if(sum%2==0)
        //         {
        //             total++;
        //         }
        //     }
        // }
        // System.out.println("total = " + total);
        // int result=1;
        // int count=1;
        // for(int i=1;i<arr.length;i++){
        //     boolean flag=true;
        //     for(int j=0;j<i;j++)
        //         {
                
        //         if(arr[i]>arr[j]){
        //             flag=false;
        //             break;
        //         }
              
        //     }
        //     if(flag==true)
        //         count++;
        // }
        // System.out.print("Total count="+count);

        //tcs
        System.out.println("Enter the size of the array");
        int size=sc.nextInt();
        int[] arr1=new int[size];
        int arr2[]=new int[size];
        System.out.println("Enter the elements  array1");
        for(int i=0;i<size;i++)
        {
            arr1[i]=sc.nextInt();
            

        }
        System.out.println("Enter the elements  array2");
        for(int i=0;i<size;i++)
        {
            arr2[i]=sc.nextInt();
            

        }
        int time=0;
        for(int i=0;i<arr1.length;i++){
            for(int j=0;j<arr2.length;j++)
            {
                    if(i==j){
                    int res=arr1[i]-arr2[j];
                    time=time+res;
                    System.out.print("time="+time);
                  
                    }
            }
        }
        
    }
    
}
