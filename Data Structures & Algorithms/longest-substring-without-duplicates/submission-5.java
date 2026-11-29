class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashSet<Character> list = new HashSet<>();
        int left = 0;
        int res = 0;
        for(int r = 0; r < s.length(); r++){
            while(list.contains(s.charAt(r))){
                list.remove(s.charAt(left));
                left++;
            }
            list.add(s.charAt(r));
            res = Math.max(res, r - left + 1);
        }

        return res;
    }
}
