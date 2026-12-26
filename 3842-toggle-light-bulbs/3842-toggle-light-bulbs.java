class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {

        Set<Integer>set= new HashSet<>();

        for(int bul:bulbs){
            if(set.contains(bul)){
                set.remove(bul);
            }else{
                set.add(bul);
            }
        }

        List<Integer>list= new ArrayList<>(set);

        Collections.sort(list);
        return list;
        
    }
}