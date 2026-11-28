class Solution {
    public boolean checkString(String s) {

        boolean apr= false;

        for(char ch: s.toCharArray()){

            if( apr && ch == 'a'){
                return false;
            }

            if(ch =='b'){
               apr= true;

            }
        }
        return true;
        
    }
}