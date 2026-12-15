class Solution {
    public int trap(int[] height) {
        int left=0;
        int right=height.length-1;
        int l=0;
        int r=0;
        int res=0;
        while(left<=right){
            if(height[left]<=height[right]){
            if(height[left]>=l){
                l=height[left];
            }
            else{
                res+=l-height[left];
            }
            left++;

        }
        else{
            if(height[right]>=r){
            r=height[right];}
            else{
            res+=r-height[right];}
            right--;
        }
        
    }
    return res;
}
}
