class Solution {
    public int[] simulateArray(int[] nums, int k) {
        int n=nums.length;
        for(int j=0;j<k;j++)
        {
            int[] u=Arrays.copyOf(nums,n);
            for(int i=0;i<n;i++)
            {
                if(i>0 && nums[i]>nums[i-1])
                {
                    u[i]++;
                }
                if(i<n-1 && nums[i]<=nums[i+1])
                {
                    u[i]--;
                }
            }
            nums=u;
        }
        return nums;
    }
}