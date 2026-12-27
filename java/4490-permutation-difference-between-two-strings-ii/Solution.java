class Solution {
    public long findPermutationDifference(String s, String t) {
        Queue<Integer>[] i=new ArrayDeque[26];
        for(int j=0;j<26;j++)
        {
            i[j]=new ArrayDeque<>();
        }
        for(int j=0;j<s.length();j++)
        {
            i[s.charAt(j)-'a'].offer(j);
        }
        long d=0;
        for(int j=0;j<t.length();j++)
        {
            int a=i[t.charAt(j)-'a'].poll();
            d+=Math.abs(a-j);
        }
        return d;
    }
}