class Solution {

    public String encode(List<String> strs) {
        String encodeStr = "";

        for (String s : strs) {
            List<Character> sChars = s.chars().mapToObj(c -> (char) c).collect(Collectors.toList());
            encodeStr = encodeStr + sChars.size() + "#" + s;
        }
        
        System.out.println(encodeStr);

        return encodeStr;
    }

    public List<String> decode(String str) {
        ArrayList<String> res = new ArrayList<>();
        int i = 0;

        while (i < str.length()) {
            int j = i;

            while (str.charAt(j) != '#') {
                j++;
            }
            int length = Integer.parseInt(str.substring(i, j));

            j++;
            res.add(str.substring(j, j + length));

            i = j + length;
        }


        return res;
    }
}
