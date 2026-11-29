class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> list = new HashSet<>();
        for(int num : nums){
            list.add(num);
        }
        int longest = 0;
        for(int num : list){
            if(!list.contains(num - 1)){
                int length = 1;
                while(list.contains(num + length)){
                    length++;
                }
                longest = Math.max(length, longest);
            }
        }

        return longest;
    }
}
