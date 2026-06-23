import java.util.Scanner;
public class Swapping_Array {
    // public static boolean swap(int[] arr)
    // {
    //     int low=0;
    //     int high=arr.length-1;
    //     while(low<high){
    //         //SWAPPING CONDITION
    //         // int c=arr[low];
           
    //         // arr[low]=arr[high];
    //         // arr[high]=c;
    //         //PALINDROME CONDITION
    //         if(arr[low]!=arr[high]){
    //             return false;

    //         }
    //         low++;
    //         high--;


    //     }
    //     return true;
    // }
    public static boolean targetsum(int[] arr,int target){
        int low=0;
        int high=arr.length-1;
        while(low<high){
            if(arr[low]+arr[high]>target)
                high--;
            if(arr[low]+arr[high]<target)
                low++;
            if(arr[low]+arr[high]==target)
                return true;
        }
        return false;
    }
    
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter array size");
        int size=sc.nextInt();
        System.out.print("Enter array elements in a sorted order");//only for target sum
        int[] arr=new int[size];
        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();
        }
        System.out.print("Enter target value");
        int target=sc.nextInt();
       if(targetsum(arr,target)==true)
       {
            System.out.print("yes we found target sum");
       }
       else{
        System.out.print("We are unable to find target sum");
       }
        // if(swap(arr)==true){
        //     System.out.print("This array is a palindrome array");
        // }
        // else{
        // System.out.print("This array is not a palindrome array");
        // }
        // // for(int i=0;i<arr.length;i++){
        // //     System.out.print(arr[i]+" ");
}
}
    

