class Solution {
    public boolean isPalindrome(String s) {
        StringBuilder sb = new StringBuilder() ;

        s = s.toLowerCase() ; 
        for(char i : s.toCharArray()){
            if(Character.isLetterOrDigit(i)){
                sb.append(i);
            }

        }
        String ori = sb.toString();
        String rer = sb.reverse().toString(); 
        if(ori.equals(rer)){
            return true ;
        }
        return false ;

        
    }
}