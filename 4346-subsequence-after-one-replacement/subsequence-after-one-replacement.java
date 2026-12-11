class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int i = 0;
        int j = 0;
        int n = s.length();

        if (n > t.length()) {
            return false;
        }

        for (int k = 0; k < t.length(); k++) {
            char ch = t.charAt(k);

            if (j < n && s.charAt(j) == ch) {
                j++;
            }

            if (i < n) {
                j = Math.max(j, i + 1);

                if (s.charAt(i) == ch) {
                    i++;
                }
            }

            if (j == n) {
                return true;
            }
        }

        return false;
    }
}