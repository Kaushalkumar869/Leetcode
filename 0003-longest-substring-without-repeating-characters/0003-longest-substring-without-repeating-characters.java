class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashMap<Character,Integer> hm = new HashMap<>();
        int left = 0;
        int right = 0;
        int max = 0;
        while(right<s.length()){
            if(hm.containsKey(s.charAt(right))){
                int prev = hm.get(s.charAt(right));
                if(prev>=left)
                left = prev+1;
                hm.put(s.charAt(right),right);
            }
            else{
                hm.put(s.charAt(right),right);
            }
            max = Math.max(right-left+1,max);
            right++;
        }
        return max;
    }
}