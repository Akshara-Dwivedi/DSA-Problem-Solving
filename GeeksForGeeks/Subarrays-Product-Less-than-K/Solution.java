class Solution {
    public int countSubarray(int[] arr, int k) {
        if (k <= 1) {
            return 0;
        }

        int left = 0;
        int count = 0;
        long product = 1;

        for (int right = 0; right < arr.length; right++) {
            product *= arr[right];

            while (left <= right && product >= k) {
                product /= arr[left];
                left++;
            }

            count += right - left + 1;
        }

        return count;
    }
}