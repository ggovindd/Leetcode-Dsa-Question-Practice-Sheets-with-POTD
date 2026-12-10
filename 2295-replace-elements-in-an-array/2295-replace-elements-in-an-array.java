class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        
        HashMap<Integer,Integer>map=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            map.put(nums[i],i);

        }
        for(int j=0;j<operations.length;j++){
            int oddval=operations[j][0];
            int newval=operations[j][1];
            int index=map.get(oddval);
            nums[index]=newval;
            map.remove(oddval);
            map.put(newval,index);



        }
        return nums;
    }
}