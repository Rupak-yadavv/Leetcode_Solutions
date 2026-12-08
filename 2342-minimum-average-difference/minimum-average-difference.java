class Solution {
    public int minimumAverageDifference(int[] nums) {
       long total =0;
       for (int i :nums) {
        total+=i;
       }
       long prefix=0;
       int ans =0;
       long min=Integer.MAX_VALUE;
       for(int i =0;i<nums.length;i++){
        prefix += nums[i];
        long leftAvg = prefix / (i + 1);
        long rightAvg = (i == nums.length - 1) ? 0 : (total - prefix) / (nums.length - i - 1);
        long diff = Math.abs(leftAvg - rightAvg);
        if(min>diff){
            min=diff;
            ans=i;
        }
       }
       return ans;
    }
}