class Solution {
    public String reverseVowels(String s) {

        int left=0;
        int right=s.length()-1;
        char[] arr= s.toCharArray();

        while(left<right){
            char l= arr[left];
            char r= arr[right];
             if (isVowels(l) && isVowels(r)) {

                char temp = arr[left];
                arr[left] = arr[right];
                arr[right] = temp;

                left++;
                right--;
            }else{

                if( !isVowels(l)){
                    left++;
                }
                 if( !isVowels(r)){
                    right--;
                }
            }
        }
      
      return new String(arr);


        
    }

    boolean isVowels(char ch){
     char c = Character.toLowerCase(ch);

   
        return c == 'a' ||
               c == 'e' ||
               c == 'i' ||
               c == 'o' ||
               c == 'u';

        
    }
}