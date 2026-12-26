class TimeMap {
    private record Entry(int time, String value) {}

    // key -> 按时间递增排列的 (timestamp, value)
    private final Map<String, List<Entry>> map;

    public TimeMap() {
        map = new HashMap<>();
    }

    public void set(String key, String value, int timestamp) {
        // timestamp 严格递增，直接追加即保持有序
        map.computeIfAbsent(key, k -> new ArrayList<>()).add(new Entry(timestamp, value));
    }

    public String get(String key, int timestamp) {
        List<Entry> list = map.get(key);
        if (list == null)
            return "";

        int left = -1, right = list.size(); // 开区间 (-1, n)
        while (left + 1 < right) {
            int mid = left + (right - left) / 2;
            if (list.get(mid).time() <= timestamp) {
                left = mid; // left 一侧：time <= timestamp
            } else {
                right = mid; // right 一侧：time > timestamp
            }
        }
        return left < 0 ? "" : list.get(left).value();
    }
}
