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
    public static ListNode reverse(ListNode head){
        ListNode prev = null;
        ListNode curr = head;
        while(curr!=null){
            ListNode next = curr.next;
            curr.next=prev;
            prev=curr;
            curr = next;
        }
          return prev;
    }
    public static ListNode getkthNode(ListNode current, int k){
       
        while(current!=null && k>1){
            current=current.next;
            k--;
        }
        return current;
    }
    public ListNode reverseKGroup(ListNode head, int k) {
       if(k<=1  || head.next==null){
        return head;
       }
       ListNode temp = head;
       ListNode prevLast=null;
    while(temp!=null){
        ListNode kth = getkthNode(temp,k);
        if(kth ==null){
            if(prevLast !=null){
                prevLast.next=temp;
            }
            break;
        }
        ListNode next = kth.next;
        kth.next=null;
        reverse(temp);
        if(temp==head){
            head=kth;
        }else{
            prevLast.next=kth;
        }

        prevLast=temp;
        temp=next;
    }
    return head;
    }
}