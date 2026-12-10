class Solution {
    public int[] simulateArray(int[] nums, int k) {
        while(k > 0){
            int update[] = nums.clone();
            for(int i = 0; i< nums.length; i++){
                if(i>0 && nums[i] > nums[i-1]){
                    update[i] += 1;
                } 
                if(i< nums.length-1 && nums[i]<=nums[i+1]){
                    update[i]-=1;
                    }  
            }
            nums = update;
            k--;
        
        } return nums;
    }
}