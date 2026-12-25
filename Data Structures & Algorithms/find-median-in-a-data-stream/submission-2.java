class MedianFinder {

    PriorityQueue<Integer> lower = new PriorityQueue<>(Collections.reverseOrder());
    PriorityQueue<Integer> higher = new PriorityQueue<>();

    public MedianFinder() {
    }
    
    public void addNum(int num) {
        lower.offer(num);

        while (!lower.isEmpty() && !higher.isEmpty() && lower.peek() > higher.peek()) {
            higher.offer(lower.poll());
        }

        if (Math.abs(lower.size() - higher.size()) > 1) {
            if (lower.size() > higher.size()) {
                higher.offer(lower.poll());
            } else {
                lower.offer(higher.poll());
            }
        }
    }
    
    public double findMedian() {
        if (lower.size() == higher.size()) {
            return ((double) lower.peek() + higher.peek()) / 2;
        }

        if (lower.size() > higher.size()) {
            return lower.peek();
        } else {
            return higher.peek();
        }
    }
}
