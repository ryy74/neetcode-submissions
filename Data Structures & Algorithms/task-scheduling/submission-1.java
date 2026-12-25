class Solution {
    private record Cooldown(int freq, int timeAvailable) {}

    public int leastInterval(char[] tasks, int n) {
        int[] freq = new int[26];

        for (char c : tasks) {
            freq[c - 'A']++;
        }

        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());

        for (int f : freq) {
            if (f > 0) {
                pq.offer(f);
            }
        }

        int time = 0;

        Queue<Cooldown> q = new ArrayDeque<>();

        while (!pq.isEmpty() || !q.isEmpty()) {
            while (!q.isEmpty() && q.peek().timeAvailable() <= time) {
                pq.offer(q.poll().freq());
            }

            if (!pq.isEmpty()) {
                int curr = pq.poll();
                time++;
                if (curr > 1) {
                    q.offer(new Cooldown(curr - 1, time + n));
                }
            } else {
                time = q.peek().timeAvailable();
            }
        }

        return time;
    }
}
