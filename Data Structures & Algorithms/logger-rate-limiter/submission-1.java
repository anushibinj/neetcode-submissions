class Logger {

    private static final int INTERVAL = 10;
    Map<String, Integer> map;

    public Logger() {
        this.map = new HashMap<>();
    }
    
    public boolean shouldPrintMessage(int timestamp, String message) {
        if(map.containsKey(message)) {
            int lastPrintedAt = map.get(message);
            if(timestamp - lastPrintedAt >= INTERVAL) {
                // past time
                map.put(message, timestamp);
                return true;
            }
            return false;
        }
        map.put(message, timestamp);
        return true;
    }
}

/**
 * Your Logger object will be instantiated and called as such:
 * Logger obj = new Logger();
 * boolean param_1 = obj.shouldPrintMessage(timestamp,message);
 */
