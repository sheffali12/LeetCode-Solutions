class Solution {
    public List<String> summaryRanges(int[] nums) {
        
        List<String> result = new ArrayList<>();
        int n = nums.length;

        for(int i = 0 ; i< nums.length ;i++){
            int start = nums[i];

            while(i+1 < n && nums[i+1] == nums[i]+1){
                i++;
            }
             
             int end = nums[i];
            result.add(start == end ? String.valueOf(start) : start + "->" + end);
        }

        return result;
    }
}