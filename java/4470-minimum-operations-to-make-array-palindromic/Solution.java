class Solution {
    Map<Integer,Integer>p=new HashMap<>();
    public int minOperations(int[] nums) {
        int ops=0,n=nums.length;
        for(int i=0;i<n/2;i++)
        {
            int a=find(nums[i]),b=find(nums[n-1-i]);
            if(a!=b)
            {
                p.put(a,b);
                ops++;
            }
        }
        return ops;
    }
    int find(int x)
    {
        p.putIfAbsent(x,x);
        int r=p.get(x);
        if(r!=x)
        {
            p.put(x,r=find(r));
        }
        return r;
    }
}