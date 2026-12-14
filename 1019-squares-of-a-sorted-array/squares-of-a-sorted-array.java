class Solution {
    public int[] sortedSquares(int[] nums) {
        int len = nums.length;
        int start = 0;
        int end = len - 1;
        int res[] = new int[len];
        int index = len - 1;
        while(start <= end){
            int startNum = nums[start];
            int endNum = nums[end];
            if(Math.abs(startNum) < Math.abs(endNum)){
                res[index--] = endNum * endNum;
                --end; 
            }
            else{
                res[index--] = startNum * startNum;
                ++start;
            }
        }
        return res;
    }
}