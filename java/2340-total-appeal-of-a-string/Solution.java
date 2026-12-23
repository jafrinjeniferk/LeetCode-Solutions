class Solution {
    public long appealSum(String s) {
        int[] l=new int[26];
        Arrays.fill(l,-1);
        long t=0,sum=0;
        for(int i=0;i<s.length();i++)
        {
            int c=s.charAt(i)-'a';
            sum+=i-l[c];
            t+=sum;
            l[c]=i;
        }
        return t;
    }
}