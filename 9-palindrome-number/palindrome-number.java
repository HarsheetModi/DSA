class Solution {
    public boolean isPalindrome(int x) {
        int r =0, t, y=x;
        while(x>0){
            t = x%10;
            r = r*10 + t;
            x = x/10;
        }
        if((r-y) == 0) return true;
        return false;
    }
}