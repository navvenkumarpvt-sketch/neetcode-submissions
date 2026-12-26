class Solution {
    public int majorityElement(int[] nums) {
        Integer ele = null;
        int count = 0;
        for(int i=0;i<nums.length;i++){
            if(ele==null){
                ele = nums[i];
                count=1;
            } else if(ele==nums[i]){
                count++;
            }else if(count==0){
                ele = nums[i];
                count=1;
            }else{
                count--;
            }
        }

        count =0;
        int n = nums.length;
        for(int num :nums){
            if(num==ele){
                count++;
            }
        }

        if(count>n/2){
            return ele;
        }
        return -1;

    }
}