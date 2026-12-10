class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        List<double[]> times = new ArrayList<>();

        for (int i = 0; i < position.length; i++) {
            times.add(
                new double[]{
                    position[i],
                    (double) (target - position[i]) / speed[i]
                }
            );
        }

        times.sort((a, b) -> Double.compare(b[0], a[0]));

        int result = 0;
        double maxTime = 0;

        for (int i = 0; i < times.size(); i++) {
            if (times.get(i)[1] > maxTime) {
                result++;
                maxTime = times.get(i)[1];
            }
        }

        return result;
    }
}