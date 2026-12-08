class Solution {
    public int helper(int n){
        int rev = 0;
        while(n>0){
            rev = rev*10+n%10;
            n/=10;
        }
        return rev;
    }
    public int alternateDigitSum(int n) {
       n = helper(n);
       int sum = 0;
       int i=1;
       while(n>0){
        sum+=n%10*i;
        n/=10;
        i*=-1;
       }
       return sum;
    }
}