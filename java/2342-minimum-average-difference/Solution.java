class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        long t=0;
        for(int s:nums)
        {
            t+=s;
        }
        long ls=0;
        long md=Long.MAX_VALUE;
        int mi=0;
        for(int i=0;i<n;i++)
        {
            ls+=nums[i];
            long rs=t-ls;
            long la=ls/(i+1);
            long ra=(i==n-1)?0:rs/(n-i-1);
            long d=Math.abs(la-ra);
            if(d<md)
            {
                md=d;
                mi=i;
            }
        }
        return mi;
    }
}