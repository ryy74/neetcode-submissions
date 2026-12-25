class MedianFinder {

    PriorityQueue<Integer> lower = new PriorityQueue<>(Collections.reverseOrder());
    PriorityQueue<Integer> higher = new PriorityQueue<>();

    public MedianFinder() {
    }
    
    public void addNum(int num) {
        if (lower.isEmpty() && higher.isEmpty()) {
            lower.offer(num);
        } else if (lower.isEmpty() || higher.isEmpty()) {
            if (lower.isEmpty()) {
                if (num > higher.peek()) {
                    lower.offer(higher.poll());
                    higher.offer(num);
                } else {
                    lower.offer(num);
                }
            } else {
                if (num < lower.peek()) {
                    higher.offer(lower.poll());
                    lower.offer(num);
                } else {
                    higher.offer(num);
                }
            }
        } else {
            if (num <= lower.peek()) {
                if (lower.size() > higher.size()) {
                    higher.offer(lower.poll());
                }
                lower.offer(num);
            } else if (num >= higher.peek()) {
                if (higher.size() > lower.size()) {
                    lower.offer(higher.poll());
                }
                higher.offer(num);
            } else {
                if (higher.size() > lower.size()) {
                    lower.offer(num);
                } else {
                    higher.offer(num);
                }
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
