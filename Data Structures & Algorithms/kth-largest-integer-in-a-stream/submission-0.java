class KthLargest {
    private PriorityQueue<Integer> pq = new PriorityQueue<>();
    private int k;

    public KthLargest(int k, int[] nums) {
        for (int n : nums) {
            this.pq.offer(n);
        }

        while (pq.size() > k) {
            pq.poll();
        }

        this.k = k;
    }
    
    public int add(int val) {
        pq.offer(val);
        
        if (pq.size() > k) {
            pq.poll();
        }

        return pq.peek();
    }
}
