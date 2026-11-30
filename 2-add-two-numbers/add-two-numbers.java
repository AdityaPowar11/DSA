
class Solution {

    ListNode helper(ListNode l1 ,ListNode l2 , int carry){

        if(l1==null && l2==null && carry==0)return null;


        int ans = carry;

        if(l1!=null){
            ans+=l1.val;
            l1 = l1.next;
        }

        if(l2!=null){
            ans+=l2.val;
            l2=l2.next;
        }

        int digit = ans%10;
        carry = ans/10;


        ListNode temp = new ListNode(digit);

        temp.next = helper(l1,l2,carry);

        return temp;

        
    }
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {


        return helper(l1,l2,0);


        
    }
}