

class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int n = nums.length;
        int[] winners = new int[n - k + 1];
        int winnerIdx = 0;

        PriorityQueue<int[]> podium = new PriorityQueue<>((a, b) -> Integer.compare(b[0], a[0]));

        for (int i = 0; i < n; i++) {
           
            podium.offer(new int[]{nums[i], i});

            
            while (!podium.isEmpty() && podium.peek()[1] <= i - k) {
                podium.poll();
            }

           
            if (i >= k - 1) {
                winners[winnerIdx++] = podium.peek()[0];
            }
        }

        return winners;
    }
}
