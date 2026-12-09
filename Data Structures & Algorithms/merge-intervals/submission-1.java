class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> { return Integer.compare(a[0], b[0]); });
        List<int[]> collector = new ArrayList<>();
        collector.add(intervals[0]);
        for(int[] interval : intervals) {
            int start = interval[0];
            int end = interval[1];
            int lastEnd = collector.get(collector.size() - 1)[1];
            if(lastEnd >= start) {
                // merge
                collector.get(collector.size() - 1)[1] = Math.max(end, lastEnd);
            } else {
                // add
                collector.add(new int[]{start, end});
            }
        }
        return collector.toArray(new int[collector.size()][]);
    }
}
