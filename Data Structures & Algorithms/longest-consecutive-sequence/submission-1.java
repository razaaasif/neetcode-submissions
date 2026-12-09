class Solution {
    public int longestConsecutive(int[] nums) {
        int longestConsecutiveLen = 0;
        Set<Integer> compliment = new HashSet<>();
        for(int num : nums){
            compliment.add(num);
        }
        for(int num : compliment){
            if(!compliment.contains(num-1)){
                int currentCount = 1;
                int currentNum = num;
                while(compliment.contains(currentNum+1)){
                    currentCount++;
                    currentNum++;
                }
                longestConsecutiveLen = Math.max(longestConsecutiveLen, currentCount);
            }
        }  
                
 
        return longestConsecutiveLen;      
    }
    private boolean exists(int target, int[] nums){
        for(int num : nums){
            if(target == num) return true;
        }
        return false;
    }
}
