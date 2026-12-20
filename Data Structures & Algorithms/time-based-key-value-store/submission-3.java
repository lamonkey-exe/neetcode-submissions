class TimeMap {
    HashMap<String, ArrayList<Integer>> timetable;  // key -> list of timestamps for that key
    HashMap<String, ArrayList<String>> valuetable;  // key -> list of values for that key

    public TimeMap() {
        timetable = new HashMap<>();
        valuetable = new HashMap<>();
    }
    
    public void set(String key, String value, int timestamp) {
        if (!timetable.containsKey(key) || !valuetable.containsKey(key)) {
            // new key, initialize list
            timetable.put(key, new ArrayList<>());
            valuetable.put(key, new ArrayList<>());

            // add values to lists
            timetable.get(key).add(timestamp);
            valuetable.get(key).add(value);
        } else {
            // add values to lists
            timetable.get(key).add(timestamp);
            valuetable.get(key).add(value);
        }
    }
    
    public String get(String key, int timestamp) {
        String res = "";
        int ts = -1;
        if (!timetable.containsKey(key) || !valuetable.containsKey(key)) {
            return "";
        } else {
            int l = 0;
            int r = timetable.get(key).size() - 1;
            while (l <= r) {
                int mid = l + (r - l) / 2;

                if (timetable.get(key).get(mid) <= timestamp) {
                    ts = mid;
                    l = mid + 1;
                } else if (timetable.get(key).get(mid) > timestamp) {
                    r = mid - 1;
                }
            }
        }

        if (ts == -1) {
            return "";
        } else {
            return valuetable.get(key).get(ts);
        }
    }
}
