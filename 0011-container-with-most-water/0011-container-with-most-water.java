class Solution {
    public int maxArea(int[] heights) {
        int start = 0;
        int end = heights.length-1;
        int max_area = 0;
        while(start<end){
            int width = end - start;
            int height = Math.min(heights[start],heights[end]);
            int curr_area = width * height;
            max_area = Math.max(max_area,curr_area);
            if(heights[start]<heights[end]){
                start++;
            }
            else{
                end--;
            }
        }
        return max_area;
    }
}