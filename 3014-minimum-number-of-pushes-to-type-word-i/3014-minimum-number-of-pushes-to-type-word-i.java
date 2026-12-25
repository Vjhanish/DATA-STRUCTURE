class Solution {
    public int minimumPushes(String word) {
        int i=word.length();
         int ans=0;
        if(i<8)
        {
            return i;
        }
        else if(i<16)
        {
          ans=i%8;
          return 8+(2*ans);
        }
        else if(i<24)
        {
            ans=i%8;
            return 24+(3*ans);
        }
        else
        {
            ans=i%8;
            return 48+(4*ans);
        }
    }
}