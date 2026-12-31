class Solution {
    int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> a[0] - b[0]);
        List<int[]> res = new ArrayList<>();
        int st1 = intervals[0][0];
        int end1 = intervals[0][1];
        for(int i=1; i<intervals.length; i++){
            int st2 = intervals[i][0];
            int end2 = intervals[i][1];

            if(end1 >= st2){
                end1 = Math.max(end1 , end2);
                continue;
            }
            res.add(new int[]{st1 , end1});
            st1 = st2;
            end1 = end2;
        }
        res.add(new int[]{st1 , end1});
        return res.toArray(new int[res.size()][]);
    }
    public int[][] insert(int[][] intervals, int[] newInterval) {
        int st = newInterval[0];
        boolean insertt = true;
         List<int[]> inse = new ArrayList<>();
        for(int i=0; i<intervals.length; i++){
            if(insertt && st < intervals[i][0]){
                inse.add(newInterval);
                insertt = false;
            }
            inse.add(intervals[i]);
        }
        if(insertt){
                inse.add(newInterval);
                insertt = false;
            }

       return merge(inse.toArray(new int[inse.size()][]));

    }
}