class Solution {
    public int[] numberGame(int[] nums) {
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        for (int x : nums) minHeap.add(x);
        int[] ans = new int[nums.length];
        int k = 0;
        while (!minHeap.isEmpty()) {
            int aliceNum = minHeap.poll();
            if (minHeap.isEmpty()) {
                ans[k++] = aliceNum;
                break;
            }
            int bobNum = minHeap.poll();
            ans[k++] = bobNum;
            ans[k++] = aliceNum;
        }
        return ans;
    }
}