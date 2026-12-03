class Solution {
    public int minimumRecolors(String blocks, int k) {

        int left = 0;
        int count = 0;
        int min = Integer.MAX_VALUE;

        for (int i = 0; i < k; i++) {
            if (blocks.charAt(i) == 'W') {
                count++;
            }
        }

        min = count;

        for (int right = k; right < blocks.length(); right++) {

            if (blocks.charAt(right) == 'W') {
                count++;
            }

            if (blocks.charAt(left) == 'W') {
                count--;
            }

            left++;

            min = Math.min(min, count);
        }

        return min;
    }
}