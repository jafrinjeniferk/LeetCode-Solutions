class Solution {
    public int minStepsToTarget(int[][] grid, int[] target) {
        int m=grid.length,n=grid[0].length;
        int[][] d={{-1,0},{0,1},{1,0},{0,-1}};
        boolean[][] v=new boolean[m][n];
        Queue<int[]>q=new LinkedList<>();
        q.offer(new int[]{target[0],target[1],1});
        v[target[0]][target[1]]=true;
        while(!q.isEmpty())
        {
            int[] cur=q.poll();
            int r=cur[0],c=cur[1],s=cur[2];
            for(int b=0;b<4;b++)
            {
                if((grid[r][c] & (1<<b))!=0)
                {
                    int nr=r+d[b][0],nc=c+d[b][1];
                    if(nr<0 || nr>=m || nc<0 || nc>=n)
                    {
                        return s;
                    }
                    if(!v[nr][nc])
                    {
                        v[nr][nc]=true;
                        q.offer(new int[]{nr,nc,s+1});
                    }
                }
            }
        }
        return -1;
    }
}