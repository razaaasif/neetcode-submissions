class Solution {
    public int[] productExceptSelf(int[] nums) {
        int len = nums.length;
        int[] productArray = new int[len];
        productArray[0] = 1;
        for(int i = 1; i < len; i++){
            productArray[i] = productArray[i-1]*nums[i-1];
        }
       int prod = 1;
        for (int i = len - 1; i >= 0; i--) {
            productArray[i] *= prod;
            prod *= nums[i];
        }
        
        return productArray;
    }
}  
