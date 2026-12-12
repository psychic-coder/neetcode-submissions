class Solution {
    public int characterReplacement(String s, int k) {
        Map<Character,Integer> hm= new HashMap<>();
        int left=0;
        int maxFreq=0;
        int maxLength=0;

        for(int right=0;right<s.length();right++){
            char rightChar=s.charAt(right);
            hm.put(rightChar, hm.getOrDefault(rightChar, 0) + 1);

            maxFreq=Math.max(maxFreq,hm.get(rightChar));

            while((right-left+1)-maxFreq>k){
                char leftChar=s.charAt(left);
                hm.put(leftChar,hm.get(leftChar)-1);
                left++;
            }
            maxLength=Math.max(maxLength,right-left+1);
        }
        return maxLength;
    }
}
