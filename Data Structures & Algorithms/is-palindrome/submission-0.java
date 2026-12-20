class Solution {
    public boolean isPalindrome(String s) {
        // remove all non alphanumeric characters
        String cleanS = s.toLowerCase().replaceAll("[^a-zA-Z0-9]", "");
        int start = 0;
        int end = cleanS.length() - 1;

        for (int i = 0; i < cleanS.length(); i++) {
            if (start == end) {
                break;
            } else {
                if (cleanS.charAt(start) != cleanS.charAt(end)) {
                    return false;
                }
                start++;
                end--;
            }
        }

        return true;
    }
}
