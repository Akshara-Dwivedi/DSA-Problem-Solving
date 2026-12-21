class Solution {

    public long subArrayRanges(int[] nums) {
        return sumOfSubarrayMaximums(nums) - sumOfSubarrayMinimums(nums);
    }

    public long sumOfSubarrayMinimums(int[] nums) {
        int n = nums.length;

        int[] nsl = getNextSmallerToLeft(nums);
        int[] nsr = getNextSmallerToRight(nums);

        long sum = 0;

        for (int i = 0; i < n; i++) {
            long left = i - nsl[i];
            long right = nsr[i] - i;

            sum += (long) nums[i] * left * right;
        }

        return sum;
    }

    public long sumOfSubarrayMaximums(int[] nums) {
        int n = nums.length;

        int[] ngl = getNextGreaterToLeft(nums);
        int[] ngr = getNextGreaterToRight(nums);

        long sum = 0;

        for (int i = 0; i < n; i++) {
            long left = i - ngl[i];
            long right = ngr[i] - i;

            sum += (long) nums[i] * left * right;
        }

        return sum;
    }

    public int[] getNextSmallerToLeft(int[] nums) {
        int n = nums.length;
        int[] result = new int[n];
        int[] stack = new int[n];
        int top = -1;

        for (int i = 0; i < n; i++) {
            while (top != -1 && nums[stack[top]] >= nums[i]) {
                top--;
            }

            result[i] = (top == -1) ? -1 : stack[top];
            stack[++top] = i;
        }

        return result;
    }

    public int[] getNextSmallerToRight(int[] nums) {
        int n = nums.length;
        int[] result = new int[n];
        int[] stack = new int[n];
        int top = -1;

        for (int i = n - 1; i >= 0; i--) {
            while (top != -1 && nums[stack[top]] > nums[i]) {
                top--;
            }

            result[i] = (top == -1) ? n : stack[top];
            stack[++top] = i;
        }

        return result;
    }

    public int[] getNextGreaterToLeft(int[] nums) {
        int n = nums.length;
        int[] result = new int[n];
        int[] stack = new int[n];
        int top = -1;

        for (int i = 0; i < n; i++) {
            while (top != -1 && nums[stack[top]] <= nums[i]) {
                top--;
            }

            result[i] = (top == -1) ? -1 : stack[top];
            stack[++top] = i;
        }

        return result;
    }

    public int[] getNextGreaterToRight(int[] nums) {
        int n = nums.length;
        int[] result = new int[n];
        int[] stack = new int[n];
        int top = -1;

        for (int i = n - 1; i >= 0; i--) {
            while (top != -1 && nums[stack[top]] < nums[i]) {
                top--;
            }

            result[i] = (top == -1) ? n : stack[top];
            stack[++top] = i;
        }
        
        return result;
    }
}