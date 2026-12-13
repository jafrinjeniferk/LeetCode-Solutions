class Solution {
    public long countPairs(int[] nums, int d) {
        int[] f=new int[100];
        long ans=0;
        int g=Math.max(1,d);
        for(int j=g;j<nums.length;j++)
        {
            int s1=0,s2=0;
            for(int x=Math.abs(nums[j-g]);x>0;x/=10) s1+=x%10;
            for(int x=Math.abs(nums[j]);x>0;x/=10) s2+=x%10;
            f[s1]++;
            ans+=f[s2];
        }
        return ans;
    }
}