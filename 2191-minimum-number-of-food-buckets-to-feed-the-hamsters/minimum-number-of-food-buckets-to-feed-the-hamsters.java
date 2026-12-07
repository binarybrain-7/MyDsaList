class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        int buckets = 0;

        for (int i = 0; i < n; i++) {
            if (hamsters.charAt(i) == 'H') {
                // Best choice: place bucket on the right (i + 1) to potentially feed i + 2
                if (i + 1 < n && hamsters.charAt(i + 1) == '.') {
                    buckets++;
                    i += 2; // Skip index i + 1 (bucket) and i + 2 (already fed)
                } 
                // Fallback: place bucket on the left (i - 1)
                else if (i - 1 >= 0 && hamsters.charAt(i - 1) == '.') {
                    buckets++;
                } 
                // No adjacent empty spot available
                else {
                    return -1;
                }
            }
        }

        return buckets;
    }
}