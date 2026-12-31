class Solution {
    public int firstMissingPositive(int[] nums) {
        int min=0, ans=0;
        Set<Integer> set = new HashSet<>();
        for(int num : nums){
            if(num>=0 && !set.contains(num)){
                set.add(num);
                min = Math.min(min, num);
            }
        }

        while(set.contains(min+1)){
            min++;
            ans = min+1;
        }
        if(ans == 0){
            return ans+1;
        }
        return ans;
    }
}