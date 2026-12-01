/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode reverseList(ListNode head) {
        ListNode ptr = head;
         ArrayList<Integer> list = new ArrayList<>();
        while(ptr!=null)
        {
            list.add(ptr.val);
            ptr=ptr.next;
        }
        
        Collections.reverse(list);
        ptr = head;
        for(int i =0; i<list.size(); i++)
        {
            ptr.val=list.get(i);
            ptr=ptr.next;
        }
       return head;

        
    }
}