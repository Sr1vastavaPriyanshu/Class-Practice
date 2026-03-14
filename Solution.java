class Solution {
    public int[] twoSum(int[] nums, int target) {
        int [] res = new int [2];
        int count =0;
        for(int i = 0; i<nums.length;i++){
            for(int j = 0; j<nums.length;j++){

                
                //check if comination is possible
                if(j!= i && nums[i] + nums[j] == target){
                    if(i<j){
                        res[0] = i;
                        res[1] = j;
                    }
                    else{
                        res[0] = j;
                        res[1] = i;
                    }
                    count += 1;
                }

                
            }
        }

        return res;
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        int [] nums = {2,7,11,15};
        int target = 9;
        int [] res = sol.twoSum(nums, target);
        System.out.println(res[0] + " " + res[1]);
    }
}