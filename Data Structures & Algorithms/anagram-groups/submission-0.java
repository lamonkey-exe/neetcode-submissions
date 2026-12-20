class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> anagrams = new HashMap<>();
        char[] strsSort;
        String strsSorted;

        for (int i = 0; i < strs.length; i++) {
            strsSort = strs[i].toCharArray();
            Arrays.sort(strsSort);
            strsSorted = new String(strsSort);

            anagrams.computeIfAbsent(strsSorted, key -> new ArrayList<>()).add(strs[i]);
        }

        return new ArrayList<>(anagrams.values());
    }
}
