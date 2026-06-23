public class SuffixArray {
    public static void main(String[] args) {
        int[] nums={1,2,3,4,5};
        int n=nums.length;
        int[] suffix=new int[n];
        int[] prefix=new int[n];

        prefix[0]=nums[0];
    for(int i=1;i<nums.length;i++){
        prefix[i]=prefix[i-1]+nums[i];

    }
        suffix[n-1]=nums[n-1];
        for(int i=n-2;i>=0;i--){
        suffix[i]=suffix[i+1]+nums[i];
    
        }
        for(int i=0;i<n;i++){
             System.out.print(suffix[i]+" ");
             
              System.out.print(prefix[i]+" ");

        }
       
    }
    
}
