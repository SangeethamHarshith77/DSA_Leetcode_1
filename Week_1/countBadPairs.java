class Solution {
    public long countBadPairs(int[] nums) {
        long n = nums.length;
        long totalPairs = n * (n - 1) / 2;
        long goodPairs = 0;

        // Stores frequency of (nums[i] - i) seen so far
        Map<Integer, Long> freq = new HashMap<>();

        for (int j = 0; j < n; j++) {
            int key = nums[j] - j;
            goodPairs += freq.getOrDefault(key, 0L);
            freq.put(key, freq.getOrDefault(key, 0L) + 1L);
        }

        return totalPairs - goodPairs;
        
    }
}