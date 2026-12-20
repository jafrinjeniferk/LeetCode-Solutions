class Solution {
    public long extremumRatioSum(int[] nums) {
        long t=0;
        long s=0;
        for(int i=0;i<nums.length;i++)
        {
            if(i>0 && nums[i]==nums[i-1])
            {
                s++;
            }
            else
            {
                s=1;
            }
            t+=s;
        }
        return t;
    }
}