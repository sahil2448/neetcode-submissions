class Solution {
    public int maxArea(int[] height) {
        int maxArea = Integer.MIN_VALUE;
        
        int left  = 0;
        int right = height.length-1;

        while(left<right){
            int ht = Math.min(height[left],height[right]);
            int wt = Math.abs(right-left);
            maxArea = Math.max(maxArea, ht*wt);

            if(height[left] > height[right]){
                right--;
            } else if(height[left] <= height[right]){
                left++;
            }
        }

        return maxArea;
    }
}