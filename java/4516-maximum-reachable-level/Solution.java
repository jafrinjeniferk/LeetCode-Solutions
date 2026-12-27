class Solution {
    public int maxLevel(int x, int fastRate, int slowRate, int t) {
        while(x<100)
        {
            int r=(x<70)?fastRate:slowRate;
            if(t>=r)
            {
                t-=r;
                x++;
            }
            else
            {
                break;
            }
        }
        return x;
    }
}