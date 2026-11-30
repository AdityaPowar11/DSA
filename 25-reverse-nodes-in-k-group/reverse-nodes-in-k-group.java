
class Solution {
    public ListNode reverseKGroup(ListNode head, int k) {
        if(head ==null || head.next ==null||k==1) return head;

        //traverse to kth node
        ListNode temp = head;
        int count = 0;
        while(count<k){
            if(temp==null) return head;
            temp = temp.next;
            count++;
        }
        // reverse

        ListNode prev = null;
        ListNode curr = head;
    

        for(int i =0;i<k;i++){
            ListNode Next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = Next;
        }

        //merge

        head.next = reverseKGroup(curr,k);

        return prev;

        
    }
}