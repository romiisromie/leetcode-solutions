class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();

        int[] left = new int[n];
        int p = 0;
        for (int i = 0; i < n; i++) {
            left[i] = p - 1;
            while (p < m && t.charAt(p) != s.charAt(i)) {
                p++;
            }
            if (p < m) {
                p++;
            } else {
                p = m + 1;
            }
        }
        if (p <= m) {
            return true;
        }

        int[] right = new int[n];
        int q = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            right[i] = q + 1;
            while (q >= 0 && t.charAt(q) != s.charAt(i)) {
                q--;
            }
            if (q >= 0) {
                q--;
            } else {
                q = -2;
            }
        }

        for (int i = 0; i < n; i++) {
            if (left[i] < m && right[i] >= 0 && left[i] + 2 <= right[i]) {
                return true;
            }
        }

        return false;
    }
}