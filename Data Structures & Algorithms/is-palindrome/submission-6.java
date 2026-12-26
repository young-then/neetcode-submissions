class Solution {
    public boolean isPalindrome(String s) {
        int i =0, j = s.length()-1;
        while(i < j) {
            if (!isAlphanumeric(s.charAt(i))) {
                ++i;
                continue;
            }
            if (!isAlphanumeric(s.charAt(j))) {
                --j;
                continue;
            }
            if (toLower(s.charAt(i)) != toLower(s.charAt(j))) {
                return false;
            }
            ++i;
            --j;
        }
        return true;
    }


    private boolean isAlphanumeric(char c) {
        if (c >= 'a' && c <= 'z') {
            return true;
        }
        if (c >= 'A' && c <= 'Z') {
            return true;
        }
        if (c >= '0' && c <= '9') {
            return true;
        }
        return false;
    }

    private char toLower(char c) {
        if (c >= 'A' && c <= 'Z') {
            return (char) (c + ('a' - 'A'));
        }
        return c;
    }
}
