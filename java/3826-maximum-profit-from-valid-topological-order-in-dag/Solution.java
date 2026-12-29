class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int s=1<<n;
        int[] need=new int[n];
        for(int[] i:edges)
        {
            int u=i[0];
            int v=i[1];
            need[v]|=(1<<u);
        }
        int[] d=new int[s];
        Arrays.fill(d,-1);
        d[0]=0;
        for(int m=0;m<s;m++)
        {
            if(d[m]==-1)
            {
                continue;
            }
            int p=Integer.bitCount(m)+1;
            for(int i=0;i<n;i++)
            {
                if((m & (1<<i))!=0)
                {
                    continue;
                }
                if((m & need[i])==need[i])
                {
                    int nm=m | (1<<i);
                    int pr=d[m]+score[i]*p;
                    d[nm]=Math.max(d[nm],pr);
                }
            }
        }
        return d[s-1];
    }
}