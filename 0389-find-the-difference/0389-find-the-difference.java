class Solution {
    public char findTheDifference(String s, String t) {


        int[] feq= new int[26];


        for(int i=0;i<t.length();i++){
            
            char ch= t.charAt(i);
             feq[ch-'a']++;
        }

        for(int i=0;i<s.length();i++){
            
            char ch= s.charAt(i);
             feq[ch-'a']--;
        }

       char ch=' ';
        for(int i=0;i<26;i++){
            
            if(feq[i]>0){

              
              ch= (char) (i + 'a');
            }
        }

        return ch;

        
        
    }
}