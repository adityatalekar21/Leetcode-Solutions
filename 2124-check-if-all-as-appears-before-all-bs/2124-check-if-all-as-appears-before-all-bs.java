class Solution {
    public boolean checkString(String s) {

        for(int i = 1; i < s.length(); i++){
            char c = s.charAt(i);
            char d = s.charAt(i - 1);
            if(c == 'a' && d =='b' ){
                return false;
            }
        }
        return true;

        
    }
}