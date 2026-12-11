
class Solution {
    public boolean canMakeSubsequence(String s, String t) {

        int n = s.length();
        int m = t.length();

        int[] left = new int[n + 1];
        int[] right = new int[n + 1];

        Arrays.fill(left, -2);
        Arrays.fill(right, -1);

        left[0] = -1;

        int i = 0;

        for (int j = 0; j < m; j++) {
            if (i < n && s.charAt(i) == t.charAt(j)) {
                i++;
                left[i] = j;
            }
        }

        right[n] = m;

        i = n - 1;

        for (int j = m - 1; j >= 0; j--) {
            if (i >= 0 && s.charAt(i) == t.charAt(j)) {
                right[i] = j;
                i--;
            }
        }

        // Check which character can be replaced
        for (int k = 0; k < n; k++) {

            if (left[k] != -2 && right[k + 1] != -1) {

                if (left[k] + 1 < right[k + 1]) {
                    return true;
                }
            }
        }

        return false;
    }
}
