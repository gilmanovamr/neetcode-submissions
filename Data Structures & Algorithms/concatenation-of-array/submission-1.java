class Solution {
    public int[] getConcatenation(int[] nums) {
        int n = nums.length;
        int[] count = new int[n * 2];

        for(int i = 0; i < n; i++){
                count[i] = nums[i];
                count[i + n] = nums[i]; 
        }

        return count;
    }
}