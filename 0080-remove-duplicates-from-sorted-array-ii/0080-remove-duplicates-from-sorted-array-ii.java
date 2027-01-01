class Solution {
    public int removeDuplicates(int[] nums) {
        int j = 0;
        int count=1;
        for(int i=1; i<nums.length; i++){
            if(nums[i] == nums[j] && count<2){
                count++;
                nums[j+1]=nums[i];
                j++;
            }else if(nums[i] != nums[j]){
                count = 1;
                nums[j+1]=nums[i];
                j++;
            }
        }
        return j+1;
    }
}