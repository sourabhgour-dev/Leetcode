class Solution {
    public int secondHighest(String s) {
        int fir = -1;
        int sec = -1;
        for(int i=0; i<s.length(); i++){
            char ch = s.charAt(i);
            if(Character.isDigit(ch)){
                int dig = ch-'0';
                if(dig>fir){
                    sec = fir;
                    fir=dig;
                }else if(dig>sec && dig<fir){
                    sec = dig;
                }
            }
        }
        return sec;
    }
}