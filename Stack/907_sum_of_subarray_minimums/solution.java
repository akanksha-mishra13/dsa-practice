import java.util.*;

class Solution {
    public int sumSubarrayMins(int[] arr) {
        int n = arr.length;
        long answer = 0;
        int mod = 1_000_000_007;

        Stack<Integer> stack = new Stack<>();

        for (int i = 0; i <= n; i++) {
            int current = (i == n) ? 0 : arr[i];

            while (!stack.isEmpty() &&
                   arr[stack.peek()] > current) {

                int mid = stack.pop();

                int left = stack.isEmpty()
                        ? -1
                        : stack.peek();

                int right = i;

                long count = (long) (mid - left) * (right - mid);

                answer = (answer + count * arr[mid]) % mod;
            }

            stack.push(i);
        }

        return (int) answer;
    }
}