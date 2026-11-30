class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));

        List<int[]> merged = new ArrayList<>();
        int[] prev = intervals[0]; // initialize it

        for(int i = 1; i < intervals.length; i++) {
            if(intervals[i][0] <= prev[1]) { // is there overlap?
                prev[1] = Math.max(prev[1], intervals[i][1]); // set the end time as the maximum one.
            } else {
                merged.add(prev);
                prev = intervals[i];
            }
        }

        merged.add(prev);
        return merged.toArray(new int[merged.size()][]);
    }
}