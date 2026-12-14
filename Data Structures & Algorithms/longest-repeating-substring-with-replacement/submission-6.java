class Solution {
    public int characterReplacement(String s, int k) {
        int[] freq = new int[26];
        int maxfreq = 0;
        int left=0;
        int maxlen=0;
        for(int right=0;right<s.length();right++){
            freq[s.charAt(right)-'A']++;
            maxfreq=Math.max(maxfreq,freq[s.charAt(right)-'A']);
            if(right-left+1-maxfreq>k){
                freq[s.charAt(left)-'A']--;
                left++;
            }
            int len=right-left+1;
            maxlen=Math.max(len,maxlen);
        }
        return maxlen;
    }
}
