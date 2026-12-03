class Solution {
    public boolean isAnagram(String s, String t) {
        char[] p = s.toCharArray();
        char[] y  = t.toCharArray() ; 
        Arrays.sort(p);
        Arrays.sort(y); 

        s = new String(p);
        t = new String(y) ; 

        if(s.equals(t)){
            return true ; 
        }
        
        return false ; 
    }
}