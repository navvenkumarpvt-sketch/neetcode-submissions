class Solution {
    public int removeDuplicates(int[] nums) {
        int uniqueCount = 1;
        int firstElement = nums[0];
        for(int i =1;i<nums.length;i++){
            if(nums[i]!=firstElement){
                nums[uniqueCount++] = nums[i];
                firstElement = nums[i];
            }
        }
        return uniqueCount;
    }
}