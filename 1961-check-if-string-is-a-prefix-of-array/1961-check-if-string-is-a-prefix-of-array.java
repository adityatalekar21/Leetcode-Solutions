class Solution {
    public boolean isPrefixString(String s, String[] words) {
      int i = 0;
        for(String good : words){
            for(int j = 0; j < good.length(); j++){
                if(i == s.length() || s.charAt(i) != good.charAt(j)){
                    return false;

                }
                i++;
            }
            if(i == s.length()){
                return true;
            }
        }
        
        return false;
    }
}