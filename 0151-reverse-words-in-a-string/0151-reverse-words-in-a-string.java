class Solution {
    public String reverseWords(String s) {
        
        String[] t =  s.trim().split(" ");
        StringBuilder sb = new StringBuilder() ; 
       for(int i = t.length-1 ; i >=1 ; i --){
        if(!t[i].equals("")){
        sb.append(t[i].trim()+" ");
       }}
       sb.append(t[0]);
       return sb.toString() ; 
        
    }
}