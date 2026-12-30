class Solution {
    public String kthDistinct(String[] arr, int k) {

        Map<String,Integer> map= new HashMap<>();

        for(String n:arr){
            map.put(n,map.getOrDefault(n,0)+1);
        }  

        int count=0;

        for(String n: arr){
            if(map.get(n)==1){
                count++;
                if(count==k){
                    return n;
                }
            }
        }

        return "";

    


    }
}