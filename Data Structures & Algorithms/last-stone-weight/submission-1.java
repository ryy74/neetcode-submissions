class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());

        for (int s : stones) {
            pq.offer(s);
        }

        while (pq.size() > 1) {
            int s1 = pq.poll();
            int s2 = pq.poll();

            if (s1 == s2) {
                continue;
            } else {
                pq.offer(Math.abs(s1 - s2));
            }
        }

        if (pq.size() > 0) {
            return pq.peek();
        }
        
        return 0;
    }
}
