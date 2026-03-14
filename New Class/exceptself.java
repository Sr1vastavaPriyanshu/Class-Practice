public class exceptself {
    public int[] productExceptSelf(int[] nums) {
        int [] prefix = new int[nums.length];
        int [] suffix = new int[nums.length];
        int [] ans = new int [nums.length];

        //find prefix array
        prefix[0] = 1;
        for(int i = 1; i<nums.length ; i++){
            prefix[i] = prefix[i-1] * nums[i-1];
        }


        //find suffix array
        suffix[nums.length-1] = 1;
        for(int i = nums.length -2; i>=0 ; i--){
            suffix[i] = suffix[i+1] * nums[i+1];
        }

        //find product except self
        for(int i=0; i<nums.length; i++){
            ans[i] = suffix[i] * prefix[i];
        }

        for(int a = 0; a<ans.length; a++){
            System.out.print(ans[a] + " ");
            System.out.println(suffix[a] + " " + prefix[a]);
        }

        return ans;
    }

    public static void main(String[] args) {
        int [] arr = {1,2,3,4,5};
        exceptself e = new exceptself();
        int [] res = e.productExceptSelf(arr);

        // for(int i = 0; i<res.length; i++){
        //     System.out.print(res[i] + " ");
        // }
        
    }
} 