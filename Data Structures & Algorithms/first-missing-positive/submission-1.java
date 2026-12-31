class Solution {
    public int firstMissingPositive(int[] nums) {

        // Brute forace : O(n) & O(n)
        // Set<Integer> set = new HashSet<>();
        // for(int num : nums){
        //     if(num>0){
        //         set.add(num);
        //     }
        // }

        // int ans = 1;
        // while(set.contains(ans)){
        //     ans++;
        // }
        // return ans;

        // OPtimal approach is use cyclic sort ( keep eleemnts at it's correct index)

        for(int i=0;i<nums.length;i++){
            while(nums[i]>0 
            && nums[i]<=nums.length && nums[nums[i]-1]!=nums[i]){
                int correctIndex = nums[i]-1;

                int temp = nums[i];
                nums[i] = nums[correctIndex];
                nums[correctIndex] = temp;
            }
        }

        for(int i=0;i<nums.length;i++){
            if(nums[i]!=i+1){
                return i+1;
            }
        }
        return nums.length+1;
    }
}