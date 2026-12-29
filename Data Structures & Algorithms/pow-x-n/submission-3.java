class Solution {
    public double myPow(double x, int y) {
     double res=1;
        long n=y;

        if(n<0){
            x=1/x;
            n=-n;
        }

        while(n>0){
            if((n&1)==1){
                res=res*x;
            }
            x=x*x;
            n=n>>1;
        }
        return res;
    }
}
