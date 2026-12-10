class TimeMap {

    record Entry(int timestamp, String value) {}

    private Map<String, List<Entry>> dict;

    public TimeMap() {
        dict = new HashMap<>();
    }
    
    public void set(String key, String value, int timestamp) {
        dict.computeIfAbsent(
            key, 
            k -> new ArrayList<>()
        ).add(new Entry(timestamp, value));
    }
    
    public String get(String key, int timestamp) {
        if (!dict.containsKey(key)) {
            return "";
        }

        List<Entry> data = dict.get(key);

        int left = 0;
        int right = data.size() - 1;
        String result = "";

        while (left <= right) {
            int mid = (left + right) / 2;

            if (data.get(mid).timestamp() <= timestamp) {
                result = data.get(mid).value();
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return result;
    }
}
