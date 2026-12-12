class Solution {
    public long maxProduct(int[] nums) {
        long m1=0;
        long m2=0;
        for(int num:nums)
        {
            long ab=Math.abs((long)num);
            if(ab>=m1)
            {
                m2=m1;
                m1=ab;
            }
            else if(ab>m2)
            {
                m2=ab;
            }
        }
        return m1*m2*100_000L;
    }
}