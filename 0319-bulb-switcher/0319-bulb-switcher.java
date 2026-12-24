class Solution {
    public int bulbSwitch(int n) {
        int res=0;
        for(int i=1;i<=n;i++) {
            double sqrt=Math.sqrt(i);
            if(sqrt==(int)sqrt) res++;
        }
        return res;
    }
}