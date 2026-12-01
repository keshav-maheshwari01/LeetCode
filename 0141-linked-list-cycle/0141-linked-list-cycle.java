/**
 * Definition for singly-linked list.
 * class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public boolean hasCycle(ListNode head) {

        ListNode current = head ; 
        ListNode dummy = head ; 


        while( dummy!=null && dummy.next!=null   ){
            current = current.next ; 
            dummy = dummy.next.next ; 
            if(current== dummy){
                return true ;
            }
            
                
            }
        
        return false ;
        
        
    }
}