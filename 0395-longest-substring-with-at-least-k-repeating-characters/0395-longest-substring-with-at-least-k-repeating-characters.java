class Solution {
    public int longestSubstring(String s, int k) {

        if(s.length()<k){
            return 0;
        }

        Map<Character,Integer>map= new HashMap<>();

        for(char ch:s.toCharArray()){
            map.put(ch,map.getOrDefault(ch,0)+1);
        }

        for(int i=0;i<s.length();i++){

            char ch= s.charAt(i);

            if(map.get(ch)<k){

                String left= s.substring(0,i);

                String right= s.substring(i+1);

                int leftAnswer=longestSubstring(left,k);
                 int rightAnswer=longestSubstring(right,k);

                 return Math.max(leftAnswer,rightAnswer);

            }
        }

        return s.length();


        
    }
}