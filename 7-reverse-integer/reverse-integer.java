class Solution {
    public int reverse(int x) {
        int y = Math.abs(x);
        if(y == 0) return 0;
        int r = 0, t, rr = 0;
        while(y > 0){
            t = y % 10;
            rr = (r*10) + t;
            if(rr/10 != r) return 0;
            r = rr;
            y = y/10;
        }
        return Integer.signum(x) * rr;
    }
}