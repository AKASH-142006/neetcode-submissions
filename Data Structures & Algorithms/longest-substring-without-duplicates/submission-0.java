class Solution {
    public int lengthOfLongestSubstring(String s) {
        int length=s.length();
        int max=0;
        for(int i=0;i<length;i++){
            Set<Character> ch=new HashSet<>();
            for(int j=i;j<length;j++){
                char c=s.charAt(j);
                if(ch.contains(c))
                   break;
                ch.add(c);
                max=Math.max(max,ch.size());
            }

        }
        return max;
    }
}
