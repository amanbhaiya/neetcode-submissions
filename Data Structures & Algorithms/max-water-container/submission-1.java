class Solution {
    public int maxArea(int[] heights) {
        int left = 0;
        int right = heights.length - 1;
        int res = 0;

        while(left < right){
            int maxHeight = Math.min(heights[left], heights[right]);
            int maxWidth = right - left;
            int water = maxHeight * maxWidth;
            if(water > res){
                res = water;
            }
            if(maxHeight == heights[left]){
                left++;
            } else if(maxHeight == heights[right]){
                right--;
            }
        }
        return res;
    }
}
