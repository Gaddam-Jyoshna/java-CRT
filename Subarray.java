import java.util.Scanner;
public class Subarray {
    public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter the size of array");  
    int size=sc.nextInt();
    int arr[]=new int[size];
    int count=0;
    int max=Integer.MIN_VALUE;
    int k=sc.nextInt();
    // int a=0;
    // int b=0;
    int prod=1;
    int sum=0;
    System.out.println("Enter the elements of array");
    for(int i=0;i<size;i++){
        arr[i]=sc.nextInt();
    }
    System.out.println("finding sub arrays ");
    // for(int i=0;i<arr.length;i++){
    //     prod=prod*arr[i];
    //     if(prod<k){
    //         count++;

    //     }
    // }
    // System.out.print("The count of substring:"+count);
    for(int i=0;i<arr.length;i++){
        sum=sum+arr[i];
        if(sum==k){
            count++;

        }
    }
    System.out.print("The count of substring:"+count);
    // for(int i=0;i<arr.length;i++){
    //     for(int j=i;j<arr.length;j++){
    //           int sum=0;
             
    //         for(int k=i;k<=j;k++)
    //             {
                    
    //             //System.out.print(arr[k]+" "); 
    //             sum=sum+arr[k];
               
    //           }
    //             if(sum>max){
    //                 max=sum;
    //                 a=i;
    //                 b=j;
    //                 //count++; 
    //                 // System.out.println("Maximum sub array is "+sum);
    //                 // for(int h=i;h<=j;h++){
    //                 //     System.out.print(arr[h]+" ");
    //                 // }
    //                 // System.out.println();
    //             } 
                 
               
           
    //     }
        
    // }
    // //System.out.println("total count"+count);
    // System.out.println("total max  "+max);
    // for(int i=a;i<=b;i++){
    //     System.out.print(arr[i]+" ");
    // }

}
}
