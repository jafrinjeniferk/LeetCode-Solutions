class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        int[] f=new int[26];
        for(char c:word.toCharArray())
            {
                f[c-'a']++;
            }
        int t=0;
        for(int i=0;i<chars.length();i++)
        {
            char ta=chars.charAt(i);
            t+=Math.min(f[ta-'a'],limits[i]);
        }
        return t;
    }
}