class Solution {
    public int[] twoSum(int[] nums, int target) {
        int a = 0;
        int[] b = new int[2];
        for(int i = 0; i < nums.length; i++){
                a = target - nums[i];
            for(int t = i + 1; t < nums.length; t++){
                
                if(a == nums[t]){
                b[0] = i;
                b[1] = t;
                }
            }
            
        }
        return b;
    }
}
