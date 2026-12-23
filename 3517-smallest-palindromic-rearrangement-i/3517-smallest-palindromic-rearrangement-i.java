class Solution {
    public String smallestPalindrome(String s) {
        int[] freq=new int[26];

        for(int i=0; i < s.length(); i++){
            int indx=s.charAt(i) - 'a';
            freq[indx]++;
        }

        StringBuilder ans = new StringBuilder();
        char middle=' ';

        int i=0; 
        while(i < 26) {
            int count=freq[i] / 2;
            char ch=(char) (i + 97);

            if(freq[i] % 2 != 0) middle=(char) ch;

            for(int j=0; j < count; j++){
                ans.append(ch);
            }
            i++;
            
        }

        String str;

        String left = ans.toString();
        String right = new StringBuilder(left).reverse().toString();

            if(middle != ' ') return left+ middle + right;
            return left + right;
    }
}