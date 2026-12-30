class Solution {
    public int[][] intervalIntersection(int[][] firstList, int[][] secondList) {
        List<int[]> res = new ArrayList<>();
        int i=0;
        int j=0;
        while(i<firstList.length && j<secondList.length){
            int st1 = firstList[i][0];
            int end1 = firstList[i][1]; 
            int st2 = secondList[j][0];
            int end2 = secondList[j][1];
            if(st1<=st2){
                if(st2<=end1){
                    int s = Math.max(st1 , st2);
                    int e = Math.min(end1 , end2);
                    res.add(new int[]{s , e});
                }
            }else{
                if(st1<=end2){
                    int s = Math.max(st1 , st2);
                    int e = Math.min(end1 , end2);
                    res.add(new int[]{s , e});
                }
            }

            if(end1<=end2){
                i++;
            }else{
                j++;
            }
        }

        return res.toArray(new int[res.size()][]);
    }
}