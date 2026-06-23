public class SearchingAlgorithms {
    public static void binary(int[] arr, int target){
        int low=0;
        int high=arr.length-1;
        int i=0;
        boolean flag=false;
        while(low<=high){
            int mid=(low+high)/2;
            if(arr[mid]==target){
                flag=true;
                System.out.println("Target found at "+mid+" index ");
                break;
            }
            else if(arr[mid]<target){
                low=mid+1;

            }
            else{
                high=mid-1;
            }
        }
        if(flag==false)
            System.out.println("Target Not Found");
    }
    public static void main(String[] args) {
        int[] nums={1,2,3,4,5,6,7};
        int target=10;
        binary(nums, target);
    }
    
}
