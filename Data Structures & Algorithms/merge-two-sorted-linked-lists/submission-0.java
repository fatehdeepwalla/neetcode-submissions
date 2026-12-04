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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode i=list1;
        ListNode j=list2;
        ListNode head=new ListNode();
        ListNode k=head;
        while(i!=null && j!=null){
            if(i.val<=j.val){
                ListNode temp=new ListNode(i.val,null);
                k.next=temp;
                k=temp;
                i=i.next;
            }
            else{
                ListNode temp=new ListNode(j.val,null);
                k.next=temp;
                k=temp;
                j=j.next; 
            }
        }
        while(i!=null){
            ListNode temp=new ListNode(i.val,null);
            k.next=temp;
            k=temp;
            i=i.next;
        }
        while(j!=null){
            ListNode temp=new ListNode(j.val,null);
            k.next=temp;
            k=temp;
            j=j.next; 
        }
        
        return head.next;
    }
}