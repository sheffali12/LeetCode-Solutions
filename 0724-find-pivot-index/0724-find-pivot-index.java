class Solution {
    public int pivotIndex(int[] nums) {
        int rightSum= 0 ;
        for(int num:nums){
            rightSum += num;
        }

        int leftSum = 0 ;
        //iterate through the array ;

        for(int i = 0 ; i<nums.length ; i++){
            //update right sum 
            rightSum = rightSum-nums[i];

            //Check if the sum is equal to right sum
            if(leftSum==rightSum){
                return i ;
            }

          
            leftSum = leftSum+nums[i];
        } 
        return -1;
    }
}