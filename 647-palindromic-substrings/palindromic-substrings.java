class Solution {

    Boolean check_palindrome(int i, int j, String s) {

        if (i == j) return true;
        while (i < j) {
            if (s.charAt(i) == s.charAt(j)) {
                i++;
                j--;
            } else
                return false;
        }

        return true;
    }

    public int countSubstrings(String s) {

        int count = 0;

        for (int i = 0; i < s.length(); i++) {
            for (int j = s.length() - 1; j >= i; j--) {

                if (check_palindrome(i, j, s)) {
                    count++;
                }

            }
        }

        return count;

    }
}