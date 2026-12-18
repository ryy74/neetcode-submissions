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

        Queue<Cooldown> q = new ArrayDeque<>();

        int time = 1;

        while (!pq.isEmpty() || !q.isEmpty()) {
            if (!q.isEmpty() && q.peek().timeAvailable <= time) {
                pq.offer(q.poll().freq);
            }

            if (!pq.isEmpty()) {
                int remaining = pq.poll() - 1;
                if (remaining > 0) {
                    q.offer(new Cooldown(remaining, time + n + 1));
                }
            }

            time++;
        }

        return time - 1;
    }
}
