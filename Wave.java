import java.util.ArrayList;
import java.util.List;

public class Wave {
    public static void main(String[] args) {
        int[][] arr={
            {1,2,3},
            {4,5,6},
            {7,8,9},
            
        };
        List<Integer> li=new ArrayList<>();
        int cols=arr[0].length;
        int rows=arr.length;
        int[][] ans=new int[rows][cols];
        for(int j=0;j<cols;j++)
            {
            if(j%2==0)
        {
            for(int i=0;i<rows;i++){
         
            System.out.print(arr[i][j]+" ");
         
            }
        }
        else{
            for(int i=rows-1;i>=0;i--){
                System.out.print(arr[i][j] +" ");
            }
        }
        // for(int i: li)
        // {
        //     System.out.print(li);

        // }
     
    }
    
}
}
