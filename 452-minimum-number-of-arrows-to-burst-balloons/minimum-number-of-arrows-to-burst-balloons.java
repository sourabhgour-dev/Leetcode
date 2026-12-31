class Solution {
    public int findMinArrowShots(int[][] points) {
        Arrays.sort(points, (a, b) -> Integer.compare(a[0], b[0]));
        int prev[] = new int[2];
           prev = points[0];
        int cnt = 1;
        for(int i=1; i<points.length; i++){
            int prevSt = prev[0];
            int prevEnd = prev[1];
            int currSt = points[i][0];
            int currEnd = points[i][1];

            if(currSt > prevEnd){//no overlap
                cnt++;
                prev = points[i];
            }else{ // overlap
                prev[0] = Math.max(prevSt , currSt);
                prev[1] = Math.min(prevEnd , currEnd);

            }
        }
        return cnt;
    }
}