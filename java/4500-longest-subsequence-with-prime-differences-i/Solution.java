class Solution {
    public int longestGoodSubsequence(int[] nums) {
        int n=nums.length;
        if(n==0)
        {
            return 0;
        }
        return (n+1)/2;
    }
}