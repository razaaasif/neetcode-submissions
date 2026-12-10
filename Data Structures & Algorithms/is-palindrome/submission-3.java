class Solution {
    public boolean isPalindrome(String s) {
        int len = s.length();
        int left = 0;
        int right = len-1;

        while(left < right){
            while(left < right && !isValid(s.charAt(left))) left++;
            while(left < right && !isValid(s.charAt(right))) right--;
            if(toLower(s.charAt(left)) != toLower(s.charAt(right))){
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
    private char toLower(char ch){
        if(ch >= 'A' && ch <= 'Z') return (char) (ch + ('a' - 'A'));
        return ch;
    }
    private boolean isValid(char ch){
        return (ch >= 'a' && ch <= 'z')
        || (ch >= 'A' && ch <= 'Z') 
        || (ch >= '0' && ch <= '9');
    }
}
