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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        int carry=0;
        if(l1==null||l2==null){
            if(l1==null)
                return l2;
            if(l2==null)
                return l1;
        }
        ListNode curr1=l1,curr2=l2;ListNode n=new ListNode();
        ListNode head=n;
        while(curr1!=null&&curr2!=null){
            int sum=carry+curr1.val+curr2.val;
            carry=sum/10;
            head.next=new ListNode(sum%10);head=head.next;
            curr1=curr1.next;curr2=curr2.next;
        }
        while(curr1!=null){
            int sum=carry+curr1.val;
            carry=sum/10;
            head.next=new ListNode(sum%10);head=head.next;
            curr1=curr1.next;
        }
        while(curr2!=null){
            int sum=carry+curr2.val;
            carry=sum/10;
            head.next=new ListNode(sum%10);head=head.next;
            curr2=curr2.next;
        }
        if(carry!=0){
            head.next=new ListNode(carry);
        }
        return n.next;
    }
}
