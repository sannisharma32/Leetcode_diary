class Solution {
    public int secondHighest(String s) {

        int result = -1;
        int max = -1;

        for (char ch : s.toCharArray()) {

            if (Character.isDigit(ch)) {

                int n = ch - '0';

                if (n > max) {
                    result = max;
                    max = n;
                } 
                else if (n < max && n > result) {
                    result = n;
                }
            }
        }

        return result;
    }
}