class Solution {
    public String replaceDigits(String s) {
         
         StringBuilder sb= new StringBuilder(s);

         for(int i=0;i<s.length();i++){
            if(Character.isDigit(s.charAt(i))){
                int digit= s.charAt(i)- '0';
                sb.setCharAt(i, (char) (s.charAt(i - 1) + digit));


            }
         }

         return sb.toString();
    }


}