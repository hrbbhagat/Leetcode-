class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int n = piles.length;
        int low = 1;
        int max = 0;

        // Find the maximum element
        for (int i = 0; i < n; i++) {
            if (piles[i] > max) {
                max = piles[i];
            }
        }

        int high = max;
        int result = -1;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            long requiredHours = 0;

            // Calculate the required hours directly
            for (int i = 0; i < n; i++) {
                requiredHours += piles[i] / mid;

                if (piles[i] % mid != 0) {
                    requiredHours++;
                }
            }

            if (requiredHours > h) {
                low = mid + 1;
            } 
            else {
                result = mid;
                high = mid - 1;
            }
        }

        return result;
    }
}