import java.util.Scanner;
public class TwoDArray {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter number of rows");
        int rows=sc.nextInt();
        System.out.print("Enter number of columns");
        int column=sc.nextInt();
//         int[][] arr1={
//             {1,2,3,4},
//             {5,6,7,8},
//             {9,10,11,12},
//             {13,14,15,16}
//         };
//         int[][] arr2=new int[rows][column];
//          int[][] arr3=new int[rows][column];
//         for(int i=0;i<rows;i++){
//             for(int j=0;j<arr2[i].length;j++){
//                 arr2[i][j]=sc.nextInt();
//             }
//         }
//         // for(int i=0;i<rows;i++){
//         //     for(int j=0;j<column;j++){
//         //         arr3[i][j]=arr1[i][j]+arr2[i][j];
//         //     }
//         // }
//         System.out.println("Printing arr1");
//             for(int i=0;i<rows;i++){
//             for(int j=0;j<column;j++){
//                 System.out.print(arr1[i][j]+" ");
//             }
//             System.out.println();
//         }
//          System.out.println("Printing arr2");
//          for(int i=0;i<rows;i++){
//             for(int j=0;j<column;j++){
//                 System.out.print(arr2[i][j]+" ");
//             }
//             System.out.println();
//         }
//          System.out.println("Printing left diagonal elementsof two arrays");
//          for(int i=0;i<rows;i++){
//             for(int j=0;j<column;j++){
//                 if(i==j){
        
//                 System.out.print(arr2[i][j]+" ");
//             }
           
//         }
        
//     } 
//     System.out.println("Printing right diagonal elementsof two arrays");  
//     for(int i=0;i<rows;i++){
//             for(int j=0;j<column;j++){
//                 if(i+j==2){
        
//                 System.out.print(arr2[i][j]+" ");
//             }
           
//         }
        
//     }
//     int i=0;
//     int j=2;
//     while(j>=0){
//         System.out.println();
//         System.out.print(arr2[i][j]+" ");
//         i++;
//         j--;
//     }
int [][] arr=new int[rows][column];
for(int i=0;i<rows;i++){
    for(int j=0;j<column;j++){
        arr[i][j]=sc.nextInt();
    }
}
System.out.println("Finding maximum elements in each row");
for(int i=0;i<rows;i++){
    int maxi=Integer.MIN_VALUE;
    for(int j=0;j<column;j++){
       

       maxi=Math.max(maxi,arr[i][j]);

    }
    System.out.println("Maximum element in row "+(i+1) +" is " + maxi);
}
       
    }
    
}
