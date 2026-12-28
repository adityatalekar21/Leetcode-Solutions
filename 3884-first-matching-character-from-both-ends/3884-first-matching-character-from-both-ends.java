class Solution {
    public int firstMatchingIndex(String s) {
        int  n = s.length();

        for(int i = 0 ; i <= n / 2; i++){
            int c = s.charAt(i);
            int d = s.charAt(n - i - 1);

            if(c == d){
                return i;
            }
        }
        return -1;
    }
}