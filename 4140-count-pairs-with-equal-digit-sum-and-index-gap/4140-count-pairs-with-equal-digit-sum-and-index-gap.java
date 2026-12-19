class Solution {
    public long countPairs(int[] nums, int d) {
        

        Map<Integer,Integer>map= new HashMap<>();
        long ans=0;
        for(int j=d;j<nums.length;j++){
            
            int i=j-d;

            int sum1=dightSum(nums[i]);
            int sum2=dightSum(nums[j]);

            map.put(sum1,map.getOrDefault(sum1,0)+1);

            ans+= map.getOrDefault(sum2,0);


        }

        return ans;
    }

    int dightSum (int n){
            int sum=0;
        while(n>0){
             sum+= n%10;
              n /=10;
        }

        return sum;
    }

}