class Solution {
    private record Interval(int length, int end) {}

    public int[] minInterval(int[][] intervals, int[] queries) {
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
        
        int[][] sortedQueries = new int[queries.length][2];

        for (int i = 0; i < queries.length; i++) {
            sortedQueries[i][0] = queries[i];
            sortedQueries[i][1] = i;
        }

        Arrays.sort(sortedQueries, (a, b) -> Integer.compare(a[0], b[0]));

        int[] result = new int[queries.length];
        Arrays.fill(result, -1);
        int curr = 0;
        PriorityQueue<Interval> pq = new PriorityQueue<>((a, b) -> Integer.compare(a.length(), b.length()));

        for (int i = 0; i < queries.length; i++) {
            int val = sortedQueries[i][0];
            int index = sortedQueries[i][1];

            while (curr < intervals.length && intervals[curr][0] <= val) {
                pq.offer(new Interval(intervals[curr][1] - intervals[curr][0] + 1, intervals[curr][1]));
                curr++;
            }

            while (!pq.isEmpty() && pq.peek().end() < val) {
                pq.poll();
            }

            if (!pq.isEmpty()) {
                result[index] = pq.peek().length();
            }
        }

        return result;
    }
}
