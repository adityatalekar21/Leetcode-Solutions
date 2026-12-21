class Solution {
    public int calculateScore(String word, String chars, int[] limits) {

        HashMap<Character, Integer> map = new HashMap<>();

        for(char c: word.toCharArray()){
            map.put(c ,map.getOrDefault( c,0) +1);

        }
        int sum = 0;
        for(int i = 0; i < chars.length(); i++){
            char h = chars.charAt(i);
            if(map.containsKey(h)){
                int freq = map.get(h);
                int list = limits[i];

                sum+= Math.min(freq, list);
            }
        }
        return sum;
    }
}