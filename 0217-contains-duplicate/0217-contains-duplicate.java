class Solution {
    public boolean containsDuplicate(int[] nums) {
        Arrays.sort(nums);
        for(int i = 0;i<nums.length-1;i++){
            int right = i+1;
            if(nums[i]==nums[right]){
                return true;
            }
        }
    return false;
    }
}