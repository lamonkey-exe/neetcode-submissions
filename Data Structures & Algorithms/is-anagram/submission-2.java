class Solution {
    public boolean isAnagram(String s, String t) {
        char[] sWord = s.toCharArray();
        char[] tWord = t.toCharArray();

        if (sWord.length != tWord.length) {
            return false;
        }

        Arrays.sort(sWord);
        Arrays.sort(tWord);

        for (int i = 0; i < sWord.length; i++) {
            if (sWord[i] != tWord[i]) {
                return false;
            }
        }

        return true;
    }
}
