class Solution {
    public int minDeletion(String s, int k) {
        
        Map<Character, Integer> map= new HashMap<>();

        char[]arr= s.toCharArray();

        for(char ch: arr){

            map.put(ch, map.getOrDefault(ch,0)+1);
        }

        List<Integer>list= new ArrayList<>(map.values());

         Collections.sort(list);


        int ans=0;
     

        
        for(int i=0;i<list.size()-k;i++){
            ans+= list.get(i);
        }

        return ans;
    }
}