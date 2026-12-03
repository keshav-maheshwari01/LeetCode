class Solution {
    public int maxArea(int[] height) {
        int left = 0 ; 
        int right = height.length -1 ;
        int max_area = 0 ; 

        while(left < right){
            int width = right - left ; 
            int heightt = Math.min(height[left] , height[right]);
            max_area = Math.max(max_area,width*heightt) ;

            if(height[left] < height[right]){
                left++; 
            }
            else {
                right--; 
            }
        }
        return max_area; 

       

        
     
    }
}