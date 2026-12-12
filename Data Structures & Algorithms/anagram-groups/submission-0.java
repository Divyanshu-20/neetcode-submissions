class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> groups = new ArrayList<>();

        for (String s : strs) {
            boolean matchFound = false;

            for (List<String> ls : groups) {
                String x = ls.get(0);

                if (isAnagram(s, x)) {
                    ls.add(s);
                    matchFound = true;
                    break;
                }
            }

            if (!matchFound) {
                List<String> newGroup = new ArrayList<>();
                newGroup.add(s);
                groups.add(newGroup);
            }
        }

        return groups;
    }

    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }

        int[] alphabets = new int[26];

        for (int i = 0; i < s.length(); i++) {
            alphabets[s.charAt(i) - 'a']++;
            alphabets[t.charAt(i) - 'a']--;
        }

        for (int count : alphabets) {
            if (count != 0) {
                return false;
            }
        }

        return true;
    }
}