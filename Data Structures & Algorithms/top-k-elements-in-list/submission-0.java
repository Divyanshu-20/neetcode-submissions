class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        /*
        nums = [4, 4, 4, 7, 7, 2, 2, 2, 2, 9]
        k = 3
        */

        HashMap<Integer, Integer> map = new HashMap<>();
        int maxFrequency = 0;
        int maxOccuredNumber = 0;
        int[] result = new int[k];
        int inc = 0;
        // Integer - Numbers, Integer - Number of Occurences

        for (int i : nums) {
            map.put(i, map.getOrDefault(i, 0) + 1);
            //{4=3, 7=2, 2=4, 9=1}
        }

        while (k != 0) {
            for (Map.Entry<Integer, Integer> entry :
                map.entrySet()) { // for loop 4 baar nahi chalwana
                if (maxFrequency < entry.getValue()) {
                    maxFrequency = entry.getValue();
                    maxOccuredNumber = entry.getKey();
                } // Frequency
            }
            result[inc] = maxOccuredNumber;
            inc++;
            map.remove(maxOccuredNumber);
            maxFrequency = 0;
            k--;
        }

        return result;
    }
}
