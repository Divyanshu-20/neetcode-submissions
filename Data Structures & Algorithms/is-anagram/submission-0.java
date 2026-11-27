class Solution {
    public boolean isAnagram(String s, String t) {
        s = s.toLowerCase();
        t = t.toLowerCase();

        if (s.length() != t.length()) {
            return false;
        }

        int[] arr = new int[26];

        for (char i : s.toCharArray()) {
            int index = i - 'a';
            arr[index]++;
        }

        for (char i : t.toCharArray()) {
            int index = i - 'a';
            arr[index]--;
        }

        for (int count : arr) {
        if (count != 0) {
        return false;
        }
        } 
        return true; 
    }
}
