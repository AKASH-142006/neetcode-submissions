class Solution {
    public int longestConsecutive(int[] nums) {
    Set<Integer> ne=new HashSet<>();
     for(int num:nums){
        ne.add(num);
     }
     int max=0;
     for(int num:nums){
        if(!ne.contains(num-1)){
            int length=1;
            while(ne.contains(num+length)){
            length++;}
            max=Math.max(max,length);
        }

     }
     return max;
    }
}
